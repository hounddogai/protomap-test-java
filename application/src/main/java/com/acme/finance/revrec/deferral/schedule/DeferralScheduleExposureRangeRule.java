package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public record DeferralScheduleExposureRangeRule(double min, double max) implements DeferralScheduleRule {
    @Override
    public List<String> check(DeferralSchedule item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
