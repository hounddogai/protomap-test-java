package com.acme.finance.taxops.filing.allocation;

public final class ScheduledFilingRules {
    private ScheduledFilingRules() {}

    /** Starts a scheduled filing rule in status open. */
    public static ScheduledFilingRule newScheduledFilingRule(String code, String title) {
        return new ScheduledFilingRule(code, title, "", 0, 0, 0, "", 0, 0, ScheduledFilingRuleStatus.OPEN);
    }
}
