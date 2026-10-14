package com.acme.finance.revrec.deferral.proposal;

public final class DeferralLedgers {
    private DeferralLedgers() {}

    /** Starts a deferral ledger in status new. */
    public static DeferralLedger newDeferralLedger(String code, String name) {
        return new DeferralLedger(code, name, 0, 0, 0, DeferralLedgerStatus.NEW);
    }
}
