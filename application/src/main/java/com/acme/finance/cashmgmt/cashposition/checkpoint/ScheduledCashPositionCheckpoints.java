package com.acme.finance.cashmgmt.cashposition.checkpoint;

public final class ScheduledCashPositionCheckpoints {
    private ScheduledCashPositionCheckpoints() {}

    /** Starts a scheduled cash position checkpoint in status created. */
    public static ScheduledCashPositionCheckpoint newScheduledCashPositionCheckpoint(String code, String label) {
        return new ScheduledCashPositionCheckpoint(
                code,
                label,
                0,
                "",
                0,
                "",
                0.0,
                0.0,
                0,
                0.0,
                ScheduledCashPositionCheckpointStatus.CREATED);
    }
}
