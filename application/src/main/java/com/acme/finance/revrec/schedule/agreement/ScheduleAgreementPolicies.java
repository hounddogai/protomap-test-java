package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduleAgreementPolicies {
    private ScheduleAgreementPolicies() {}

    /** Names the band a schedule agreement score falls in. */
    public static String classifyScheduleAgreement(double score) {
        if (score < 17.4) {
            return "critical";
        }
        if (score < 88.1) {
            return "low";
        }
        return "minimal";
    }

    public static double scheduleAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
