package com.acme.finance.fpna.variance.cycle;

public final class VarianceLedgers {
    private VarianceLedgers() {}

    /** Starts a variance ledger in status new. */
    public static VarianceLedger newVarianceLedger(String code, String title) {
        return new VarianceLedger(code, title, "", false, "", 0, 0.0, "", "", VarianceLedgerStatus.NEW);
    }
}
