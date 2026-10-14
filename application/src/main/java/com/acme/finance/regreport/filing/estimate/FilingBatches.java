package com.acme.finance.regreport.filing.estimate;

public final class FilingBatches {
    private FilingBatches() {}

    /** Starts a filing batch in status requested. */
    public static FilingBatch newFilingBatch(String code, String label) {
        return new FilingBatch(code, label, false, "", 0, 0, "", FilingBatchStatus.REQUESTED);
    }
}
