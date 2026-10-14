package com.acme.finance.closeops.periodclose.rule;

public final class PeriodCloseRules {
    private PeriodCloseRules() {}

    /** Starts a period close rule in status created. */
    public static PeriodCloseRule newPeriodCloseRule(String code, String name) {
        return new PeriodCloseRule(code, name, 0, 0, 0, PeriodCloseRuleStatus.CREATED);
    }
}
