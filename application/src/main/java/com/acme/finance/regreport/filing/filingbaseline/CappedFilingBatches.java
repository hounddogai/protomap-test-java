package com.acme.finance.regreport.filing.filingbaseline;

import java.util.ArrayList;

public final class CappedFilingBatches {
    private CappedFilingBatches() {}

    /** Starts a capped filing batch in status requested. */
    public static CappedFilingBatch newCappedFilingBatch(String code, String title) {
        return new CappedFilingBatch(code, title, 0.0, new ArrayList<>(), 0, 0, CappedFilingBatchStatus.REQUESTED);
    }
}
