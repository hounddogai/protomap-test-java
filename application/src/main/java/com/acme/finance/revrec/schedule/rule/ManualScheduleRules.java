package com.acme.finance.revrec.schedule.rule;

public final class ManualScheduleRules {
    private ManualScheduleRules() {}

    /** Starts a manual schedule rule in status draft. */
    public static ManualScheduleRule newManualScheduleRule(String code, String name) {
        return new ManualScheduleRule(code, name, 0.0, "", "", 0, 0, 0.0, 0.0, 0, ManualScheduleRuleStatus.DRAFT);
    }
}
