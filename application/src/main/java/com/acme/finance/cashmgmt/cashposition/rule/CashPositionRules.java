package com.acme.finance.cashmgmt.cashposition.rule;

public final class CashPositionRules {
    private CashPositionRules() {}

    /** Starts a cash position rule in status new. */
    public static CashPositionRule newCashPositionRule(String code, String name) {
        return new CashPositionRule(code, name, 0.0, "", "", 0.0, "", 0.0, CashPositionRuleStatus.NEW);
    }
}
