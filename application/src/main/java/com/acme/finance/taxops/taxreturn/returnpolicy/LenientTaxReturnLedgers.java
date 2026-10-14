package com.acme.finance.taxops.taxreturn.returnpolicy;

public final class LenientTaxReturnLedgers {
    private LenientTaxReturnLedgers() {}

    /** Starts a lenient tax return ledger in status open. */
    public static LenientTaxReturnLedger newLenientTaxReturnLedger(String code, String name) {
        return new LenientTaxReturnLedger(code, name, 0, 0.0, "", "", "", false, "", LenientTaxReturnLedgerStatus.OPEN);
    }
}
