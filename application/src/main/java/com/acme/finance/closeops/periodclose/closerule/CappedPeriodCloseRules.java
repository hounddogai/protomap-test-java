package com.acme.finance.closeops.periodclose.closerule;

public final class CappedPeriodCloseRules {
    private CappedPeriodCloseRules() {}

    /** Starts a capped period close rule in status proposed. */
    public static CappedPeriodCloseRule newCappedPeriodCloseRule(String code, String label) {
        return new CappedPeriodCloseRule(
                code,
                label,
                "",
                0,
                "",
                "",
                0,
                0.0,
                "",
                "",
                "",
                CappedPeriodCloseRuleStatus.PROPOSED);
    }
}
