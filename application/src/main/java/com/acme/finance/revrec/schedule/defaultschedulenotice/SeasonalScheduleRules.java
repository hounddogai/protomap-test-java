package com.acme.finance.revrec.schedule.defaultschedulenotice;

public final class SeasonalScheduleRules {
    private SeasonalScheduleRules() {}

    /** Starts a seasonal schedule rule in status open. */
    public static SeasonalScheduleRule newSeasonalScheduleRule(String code, String name) {
        return new SeasonalScheduleRule(code, name, 0, 0.0, false, SeasonalScheduleRuleStatus.OPEN);
    }
}
