package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.CommandBase;
import frc.robot.subsystems.intake.FeederSubsystem;
import frc.robot.subsystems.shooter.IntakeLauncherSubsystem;

public class EjectCommand extends CommandBase {
    private final IntakeLauncherSubsystem intakeLauncher;
    private final FeederSubsystem feeder;

    public EjectCommand(IntakeLauncherSubsystem intakeLauncher, FeederSubsystem feeder) {
        this.intakeLauncher = intakeLauncher;
        this.feeder = feeder;
        addRequirements(intakeLauncher, feeder);
    }

    @Override
    public void execute() {
        intakeLauncher.setVoltage(-8);
        feeder.setVoltage(8);
    }

    @Override
    public void end(boolean interrupted) {
        intakeLauncher.stop();
        feeder.stop();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
