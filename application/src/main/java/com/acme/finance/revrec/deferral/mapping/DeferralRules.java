package com.acme.finance.revrec.deferral.mapping;

public final class DeferralRules {
    private DeferralRules() {}

    /** Starts a deferral rule in status new. */
    public static DeferralRule newDeferralRule(String code, String label) {
        return new DeferralRule(code, label, 0, 0, false, 0.0, 0.0, "", false, 0, DeferralRuleStatus.NEW);
    }
}
