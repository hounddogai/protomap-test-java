package com.acme.finance.fpna.driver.variance;

public final class GlobalDriverLedgers {
    private GlobalDriverLedgers() {}

    /** Starts a global driver ledger in status proposed. */
    public static GlobalDriverLedger newGlobalDriverLedger(String code, String title) {
        return new GlobalDriverLedger(code, title, "", "", 0.0, 0.0, GlobalDriverLedgerStatus.PROPOSED);
    }
}
