package com.acme.finance.investor.nav.batch;

public final class NavBatches {
    private NavBatches() {}

    /** Starts a nav batch in status requested. */
    public static NavBatch newNavBatch(String code, String label) {
        return new NavBatch(code, label, 0, "", 0.0, "", 0, NavBatchStatus.REQUESTED);
    }
}
