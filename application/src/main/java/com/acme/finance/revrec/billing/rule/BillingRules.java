package com.acme.finance.revrec.billing.rule;

public final class BillingRules {
    private BillingRules() {}

    /** Starts a billing rule in status planned. */
    public static BillingRule newBillingRule(String code, String label) {
        return new BillingRule(code, label, 0.0, false, 0, 0.0, 0.0, 0.0, BillingRuleStatus.PLANNED);
    }
}
