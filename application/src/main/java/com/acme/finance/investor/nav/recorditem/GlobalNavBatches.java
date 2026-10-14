package com.acme.finance.investor.nav.recorditem;

public final class GlobalNavBatches {
    private GlobalNavBatches() {}

    /** Starts a global nav batch in status new. */
    public static GlobalNavBatch newGlobalNavBatch(String code, String title) {
        return new GlobalNavBatch(code, title, "", "", "", 0.0, 0, "", "", "", GlobalNavBatchStatus.NEW);
    }
}
