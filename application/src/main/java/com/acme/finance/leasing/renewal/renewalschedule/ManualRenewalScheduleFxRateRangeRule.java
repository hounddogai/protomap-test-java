package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public record ManualRenewalScheduleFxRateRangeRule(double min, double max) implements ManualRenewalScheduleRule {
    @Override
    public List<String> check(ManualRenewalSchedule item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
