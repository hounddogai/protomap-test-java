package com.acme.finance.investor.nav.rule;

public final class TieredNavRules {
    private TieredNavRules() {}

    /** Starts a tiered nav rule in status draft. */
    public static TieredNavRule newTieredNavRule(String code, String title) {
        return new TieredNavRule(code, title, 0, 0, 0, 0.0, 0.0, TieredNavRuleStatus.DRAFT);
    }
}
