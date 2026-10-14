package com.acme.finance.spendctl.policybreach.mapping;

public final class TieredPolicyBreachLedgers {
    private TieredPolicyBreachLedgers() {}

    /** Starts a tiered policy breach ledger in status draft. */
    public static TieredPolicyBreachLedger newTieredPolicyBreachLedger(String code, String label) {
        return new TieredPolicyBreachLedger(
                code,
                label,
                0.0,
                0.0,
                0.0,
                0.0,
                0.0,
                "",
                "",
                "",
                "",
                TieredPolicyBreachLedgerStatus.DRAFT);
    }
}
