package com.acme.finance.cashmgmt.cashposition.draft;

public final class LenientCashPositionRules {
    private LenientCashPositionRules() {}

    /** Starts a lenient cash position rule in status created. */
    public static LenientCashPositionRule newLenientCashPositionRule(String code, String title) {
        return new LenientCashPositionRule(code, title, "", "", "", 0.0, LenientCashPositionRuleStatus.CREATED);
    }
}
