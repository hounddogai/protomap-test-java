package com.acme.finance.taxops.taxreturn.metric;

public final class TaxReturnRecords {
    private TaxReturnRecords() {}

    /** Starts a tax return record in status new. */
    public static TaxReturnRecord newTaxReturnRecord(String code, String label) {
        return new TaxReturnRecord(code, label, "", 0, "", TaxReturnRecordStatus.NEW);
    }
}
