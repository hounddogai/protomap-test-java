package com.acme.finance.investor.nav.threshold;

public final class NavRules {
    private NavRules() {}

    /** Starts a nav rule in status open. */
    public static NavRule newNavRule(String code, String title) {
        return new NavRule(code, title, 0.0, 0, 0, 0.0, 0, NavRuleStatus.OPEN);
    }
}
