package com.acme.finance.regreport.statutoryreturn.proposal;

public final class StatutoryReturnBatches {
    private StatutoryReturnBatches() {}

    /** Starts a statutory return batch in status proposed. */
    public static StatutoryReturnBatch newStatutoryReturnBatch(String code, String name) {
        return new StatutoryReturnBatch(code, name, 0, 0.0, 0, 0.0, 0.0, 0, StatutoryReturnBatchStatus.PROPOSED);
    }
}
