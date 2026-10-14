package com.acme.finance.closeops.periodclose.agreement;

public final class LenientPeriodCloseRules {
    private LenientPeriodCloseRules() {}

    /** Starts a lenient period close rule in status idle. */
    public static LenientPeriodCloseRule newLenientPeriodCloseRule(String code, String name) {
        return new LenientPeriodCloseRule(
                code,
                name,
                0,
                0,
                "",
                "",
                0.0,
                "",
                "",
                "",
                0.0,
                LenientPeriodCloseRuleStatus.IDLE);
    }
}
