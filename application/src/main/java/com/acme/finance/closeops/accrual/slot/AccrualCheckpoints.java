package com.acme.finance.closeops.accrual.slot;

public final class AccrualCheckpoints {
    private AccrualCheckpoints() {}

    /** Starts a accrual checkpoint in status created. */
    public static AccrualCheckpoint newAccrualCheckpoint(String code, String name) {
        return new AccrualCheckpoint(code, name, 0, 0.0, "", AccrualCheckpointStatus.CREATED);
    }
}
