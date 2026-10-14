package com.acme.finance.revrec.billing.checkpoint;

public final class BillingCheckpoints {
    private BillingCheckpoints() {}

    /** Starts a billing checkpoint in status open. */
    public static BillingCheckpoint newBillingCheckpoint(String code, String label) {
        return new BillingCheckpoint(code, label, "", "", 0.0, "", 0.0, 0, false, 0, BillingCheckpointStatus.OPEN);
    }
}
