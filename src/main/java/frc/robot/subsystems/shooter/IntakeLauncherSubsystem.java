package frc.robot.subsystems.shooter;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeLauncherSubsystem extends SubsystemBase {
    private final SparkMax intakeLauncherMotor;

    public IntakeLauncherSubsystem() {
        intakeLauncherMotor = new SparkMax(IntakeLauncherConfigs.intakeLauncherMotorID, MotorType.kBrushed);
        intakeLauncherMotor.configure(
                IntakeLauncherConfigs.intakeLauncherConfig,
                ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters);
    }

    public void setVoltage(double voltage) {
        intakeLauncherMotor.setVoltage(voltage);
    }

    public void stop() {
        intakeLauncherMotor.setVoltage(0);
    }
}
