package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.CommandBase;
import frc.robot.subsystems.shooter.IntakeLauncherSubsystem;

public class IntakeCommand extends CommandBase {
    private final IntakeLauncherSubsystem intakeLauncher;

    public IntakeCommand(IntakeLauncherSubsystem intakeLauncher) {
        this.intakeLauncher = intakeLauncher;
        addRequirements(intakeLauncher);
    }

    @Override
    public void execute() {
        intakeLauncher.setVoltage(7.9);
    }

    @Override
    public void end(boolean interrupted) {
        intakeLauncher.stop();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
