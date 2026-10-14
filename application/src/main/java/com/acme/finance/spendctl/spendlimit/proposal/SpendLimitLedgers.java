package com.acme.finance.spendctl.spendlimit.proposal;

public final class SpendLimitLedgers {
    private SpendLimitLedgers() {}

    /** Starts a spend limit ledger in status proposed. */
    public static SpendLimitLedger newSpendLimitLedger(String code, String label) {
        return new SpendLimitLedger(code, label, "", 0, false, "", 0, 0.0, "", 0, 0.0, SpendLimitLedgerStatus.PROPOSED);
    }
}
