package com.acme.finance.credit.creditline.segment;

public final class CreditLineLedgers {
    private CreditLineLedgers() {}

    /** Starts a credit line ledger in status new. */
    public static CreditLineLedger newCreditLineLedger(String code, String name) {
        return new CreditLineLedger(code, name, "", 0, false, false, CreditLineLedgerStatus.NEW);
    }
}
