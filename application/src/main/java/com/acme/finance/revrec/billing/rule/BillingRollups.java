package com.acme.finance.revrec.billing.rule;

public final class BillingRollups {
    private BillingRollups() {}

    /** Starts a billing rollup in status created. */
    public static BillingRollup newBillingRollup(String code, String name) {
        return new BillingRollup(code, name, "", 0.0, 0.0, BillingRollupStatus.CREATED);
    }
}
