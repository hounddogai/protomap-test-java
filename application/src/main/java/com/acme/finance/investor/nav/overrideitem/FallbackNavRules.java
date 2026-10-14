package com.acme.finance.investor.nav.overrideitem;

public final class FallbackNavRules {
    private FallbackNavRules() {}

    /** Starts a fallback nav rule in status draft. */
    public static FallbackNavRule newFallbackNavRule(String code, String label) {
        return new FallbackNavRule(code, label, "", 0, 0, 0.0, "", 0.0, "", FallbackNavRuleStatus.DRAFT);
    }
}
