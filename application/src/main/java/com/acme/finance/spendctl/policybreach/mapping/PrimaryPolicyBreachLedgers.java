package com.acme.finance.spendctl.policybreach.mapping;

public final class PrimaryPolicyBreachLedgers {
    private PrimaryPolicyBreachLedgers() {}

    /** Starts a primary policy breach ledger in status open. */
    public static PrimaryPolicyBreachLedger newPrimaryPolicyBreachLedger(String code, String title) {
        return new PrimaryPolicyBreachLedger(
                code,
                title,
                "",
                "",
                0.0,
                0.0,
                "",
                "",
                false,
                0,
                PrimaryPolicyBreachLedgerStatus.OPEN);
    }
}
