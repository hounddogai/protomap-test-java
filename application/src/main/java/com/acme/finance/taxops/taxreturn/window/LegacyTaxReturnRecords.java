package com.acme.finance.taxops.taxreturn.window;

public final class LegacyTaxReturnRecords {
    private LegacyTaxReturnRecords() {}

    /** Starts a legacy tax return record in status requested. */
    public static LegacyTaxReturnRecord newLegacyTaxReturnRecord(String code, String title) {
        return new LegacyTaxReturnRecord(code, title, 0, "", 0, "", "", LegacyTaxReturnRecordStatus.REQUESTED);
    }
}
