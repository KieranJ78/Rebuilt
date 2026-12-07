package frc.robot.subsystems.intake;

import frc.lib.subsystem.SpikeSystem;

public interface FindexerIO extends BaseIO<FindexerIO.FindexerIOInputs>, IORefresher {
    @AutoLog
    public static class FindexerIOInputs extends BaseInputClass {
        public double motorRps = 0.0; // Motor rotations per second
    }

    void setSpeed(double rps);
}
