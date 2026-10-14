package com.acme.finance.taxops.taxlot.batch;

public final class TaxLotBatches {
    private TaxLotBatches() {}

    /** Starts a tax lot batch in status idle. */
    public static TaxLotBatch newTaxLotBatch(String code, String name) {
        return new TaxLotBatch(code, name, 0.0, "", 0.0, "", "", "", 0.0, TaxLotBatchStatus.IDLE);
    }
}
