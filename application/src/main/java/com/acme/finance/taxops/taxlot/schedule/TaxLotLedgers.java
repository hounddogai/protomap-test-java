package com.acme.finance.taxops.taxlot.schedule;

public final class TaxLotLedgers {
    private TaxLotLedgers() {}

    /** Starts a tax lot ledger in status new. */
    public static TaxLotLedger newTaxLotLedger(String code, String label) {
        return new TaxLotLedger(code, label, 0.0, "", 0, 0, 0, TaxLotLedgerStatus.NEW);
    }
}
