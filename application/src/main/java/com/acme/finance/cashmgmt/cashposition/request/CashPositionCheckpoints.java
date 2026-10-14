package com.acme.finance.cashmgmt.cashposition.request;

public final class CashPositionCheckpoints {
    private CashPositionCheckpoints() {}

    /** Starts a cash position checkpoint in status open. */
    public static CashPositionCheckpoint newCashPositionCheckpoint(String code, String label) {
        return new CashPositionCheckpoint(
                code,
                label,
                false,
                0.0,
                false,
                0.0,
                0.0,
                0,
                CashPositionCheckpointStatus.OPEN);
    }
}
