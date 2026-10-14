package com.acme.finance.regreport.statutoryreturn.template;

public final class StatutoryReturnLedgers {
    private StatutoryReturnLedgers() {}

    /** Starts a statutory return ledger in status requested. */
    public static StatutoryReturnLedger newStatutoryReturnLedger(String code, String label) {
        return new StatutoryReturnLedger(
                code,
                label,
                0.0,
                0,
                0.0,
                false,
                0,
                0.0,
                StatutoryReturnLedgerStatus.REQUESTED);
    }
}
