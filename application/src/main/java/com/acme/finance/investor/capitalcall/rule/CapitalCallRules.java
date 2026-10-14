package com.acme.finance.investor.capitalcall.rule;

public final class CapitalCallRules {
    private CapitalCallRules() {}

    /** Starts a capital call rule in status proposed. */
    public static CapitalCallRule newCapitalCallRule(String code, String label) {
        return new CapitalCallRule(
                code,
                label,
                "",
                0,
                false,
                0.0,
                0.0,
                false,
                0.0,
                0.0,
                "",
                CapitalCallRuleStatus.PROPOSED);
    }
}
