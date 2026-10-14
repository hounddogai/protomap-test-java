package com.acme.finance.cashmgmt.sweep.checkpoint;

public final class SweepCheckpoints {
    private SweepCheckpoints() {}

    /** Starts a sweep checkpoint in status idle. */
    public static SweepCheckpoint newSweepCheckpoint(String code, String title) {
        return new SweepCheckpoint(code, title, false, false, 0, 0.0, 0.0, 0.0, 0.0, SweepCheckpointStatus.IDLE);
    }
}
