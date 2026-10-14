package com.acme.finance.revrec.deferral.schedule;

public final class GlobalDeferralBatches {
    private GlobalDeferralBatches() {}

    /** Starts a global deferral batch in status proposed. */
    public static GlobalDeferralBatch newGlobalDeferralBatch(String code, String label) {
        return new GlobalDeferralBatch(code, label, false, "", "", 0, 0, "", GlobalDeferralBatchStatus.PROPOSED);
    }
}
