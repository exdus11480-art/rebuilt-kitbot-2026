// Copyright (c) FIRST and other WPILib contributors.

// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.Commands.AutoAim;
import frc.robot.Commands.Drive;
import frc.robot.commands.EjectCommand;
import frc.robot.commands.FeedAndShootCommand;
import frc.robot.commands.IntakeCommand;
import frc.robot.constants.Constants;
import frc.robot.subsystems.drive.Drivetrain;
import frc.robot.subsystems.intake.FeederSubsystem;
import frc.robot.subsystems.shooter.IntakeLauncherSubsystem;
import frc.robot.subsystems.vision.VisionSubsystem;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
    // Controller
    CommandXboxController primary;

    // Subsystems
    private final IntakeLauncherSubsystem intakeLauncher;
    private final FeederSubsystem feeder;
    private final Drivetrain drive;
    private final VisionSubsystem vision;

    // Commands
    private final AutoAim autoAim;

    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {
        primary = new CommandXboxController(Constants.PRIMARY_CONTROLLER_PORT);

        intakeLauncher = new IntakeLauncherSubsystem();
        feeder = new FeederSubsystem();
        drive = new Drivetrain();
        vision = new VisionSubsystem();

        autoAim = new AutoAim(drive, vision);

        configureBindings();
    }

    /**
     * Use this method to define your trigger->command mappings.
     */
    private void configureBindings() {
        drive.setDefaultCommand(new Drive(drive, primary));

        primary.leftTrigger().whileTrue(new IntakeCommand(intakeLauncher));
        primary.rightTrigger().whileTrue(new FeedAndShootCommand(intakeLauncher, feeder));
        primary.leftBumper().whileTrue(new EjectCommand(intakeLauncher, feeder));
        primary.rightBumper().whileTrue(autoAim);
    }

    /**
     * Use this to pass the autonomous command to the main {@link Robot} class.
     *
     * @return the command to run in autonomous
     */
    public Command getAutonomousCommand() {
        return null;
    }
}
