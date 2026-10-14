package com.acme.finance.revrec.schedule.metric;

public final class ScheduledScheduleRulePolicies {
    private ScheduledScheduleRulePolicies() {}

    /** Names the band a scheduled schedule rule score falls in. */
    public static String classifyScheduledScheduleRule(double score) {
        if (score < 4.2) {
            return "watch";
        }
        if (score < 23.6) {
            return "high";
        }
        if (score < 37.2) {
            return "low";
        }
        if (score < 42.8) {
            return "critical";
        }
        return "minimal";
    }

    public static int scheduledScheduleRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
