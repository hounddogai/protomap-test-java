package com.acme.finance.revrec.deferral.allocation;

public final class DeferralBatches {
    private DeferralBatches() {}

    /** Starts a deferral batch in status open. */
    public static DeferralBatch newDeferralBatch(String code, String name) {
        return new DeferralBatch(code, name, 0.0, 0, "", 0.0, 0, DeferralBatchStatus.OPEN);
    }
}
