package com.acme.finance.revrec.schedule.slot;

public final class ScheduleRules {
    private ScheduleRules() {}

    /** Starts a schedule rule in status created. */
    public static ScheduleRule newScheduleRule(String code, String title) {
        return new ScheduleRule(code, title, false, 0, 0, 0.0, 0, "", "", 0, ScheduleRuleStatus.CREATED);
    }
}
