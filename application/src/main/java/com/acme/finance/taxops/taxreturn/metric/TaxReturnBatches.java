package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;

public final class TaxReturnBatches {
    private TaxReturnBatches() {}

    /** Starts a tax return batch in status requested. */
    public static TaxReturnBatch newTaxReturnBatch(String code, String label) {
        return new TaxReturnBatch(code, label, new ArrayList<>(), false, "", 0.0, TaxReturnBatchStatus.REQUESTED);
    }
}
