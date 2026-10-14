package com.acme.finance.taxops.filing.tier;

public final class FilingBatches {
    private FilingBatches() {}

    /** Starts a filing batch in status open. */
    public static FilingBatch newFilingBatch(String code, String name) {
        return new FilingBatch(code, name, 0, "", 0.0, FilingBatchStatus.OPEN);
    }
}
