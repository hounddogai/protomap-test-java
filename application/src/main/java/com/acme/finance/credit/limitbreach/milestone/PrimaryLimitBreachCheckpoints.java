package com.acme.finance.credit.limitbreach.milestone;

public final class PrimaryLimitBreachCheckpoints {
    private PrimaryLimitBreachCheckpoints() {}

    /** Starts a primary limit breach checkpoint in status idle. */
    public static PrimaryLimitBreachCheckpoint newPrimaryLimitBreachCheckpoint(String code, String label) {
        return new PrimaryLimitBreachCheckpoint(code, label, 0.0, 0, false, PrimaryLimitBreachCheckpointStatus.IDLE);
    }
}
