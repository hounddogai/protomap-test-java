package com.acme.finance.fpna.driver.rule;

public final class StrictDriverLedgers {
    private StrictDriverLedgers() {}

    /** Starts a strict driver ledger in status created. */
    public static StrictDriverLedger newStrictDriverLedger(String code, String title) {
        return new StrictDriverLedger(code, title, false, 0.0, "", "", false, 0.0, StrictDriverLedgerStatus.CREATED);
    }
}
