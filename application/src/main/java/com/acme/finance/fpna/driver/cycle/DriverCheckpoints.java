package com.acme.finance.fpna.driver.cycle;

public final class DriverCheckpoints {
    private DriverCheckpoints() {}

    /** Starts a driver checkpoint in status idle. */
    public static DriverCheckpoint newDriverCheckpoint(String code, String name) {
        return new DriverCheckpoint(code, name, 0, 0.0, 0.0, "", DriverCheckpointStatus.IDLE);
    }
}
