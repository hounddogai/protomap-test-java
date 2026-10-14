package com.acme.finance.revrec.schedule.metric;

public final class ScheduledScheduleRules {
    private ScheduledScheduleRules() {}

    /** Starts a scheduled schedule rule in status created. */
    public static ScheduledScheduleRule newScheduledScheduleRule(String code, String name) {
        return new ScheduledScheduleRule(code, name, "", 0, "", 0.0, 0, ScheduledScheduleRuleStatus.CREATED);
    }
}
