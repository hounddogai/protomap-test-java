package com.acme.finance.taxops.taxlot.cycle;

public final class TaxLotRecords {
    private TaxLotRecords() {}

    /** Starts a tax lot record in status proposed. */
    public static TaxLotRecord newTaxLotRecord(String code, String name) {
        return new TaxLotRecord(code, name, "", false, "", 0.0, 0, false, 0, TaxLotRecordStatus.PROPOSED);
    }
}
