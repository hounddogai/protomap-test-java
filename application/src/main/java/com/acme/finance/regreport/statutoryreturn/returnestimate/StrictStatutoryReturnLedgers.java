package com.acme.finance.regreport.statutoryreturn.returnestimate;

public final class StrictStatutoryReturnLedgers {
    private StrictStatutoryReturnLedgers() {}

    /** Starts a strict statutory return ledger in status new. */
    public static StrictStatutoryReturnLedger newStrictStatutoryReturnLedger(String code, String title) {
        return new StrictStatutoryReturnLedger(
                code,
                title,
                "",
                "",
                false,
                0.0,
                0,
                StrictStatutoryReturnLedgerStatus.NEW);
    }
}
