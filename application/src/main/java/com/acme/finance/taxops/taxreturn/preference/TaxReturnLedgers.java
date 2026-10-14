package com.acme.finance.taxops.taxreturn.preference;

import java.util.HashMap;

public final class TaxReturnLedgers {
    private TaxReturnLedgers() {}

    /** Starts a tax return ledger in status requested. */
    public static TaxReturnLedger newTaxReturnLedger(String code, String title) {
        return new TaxReturnLedger(code, title, "", 0.0, "", 0, new HashMap<>(), TaxReturnLedgerStatus.REQUESTED);
    }
}
