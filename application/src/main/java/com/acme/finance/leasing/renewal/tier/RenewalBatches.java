package com.acme.finance.leasing.renewal.tier;

public final class RenewalBatches {
    private RenewalBatches() {}

    /** Starts a renewal batch in status requested. */
    public static RenewalBatch newRenewalBatch(String code, String name) {
        return new RenewalBatch(code, name, 0, 0, 0.0, 0.0, "", "", 0, RenewalBatchStatus.REQUESTED);
    }
}
