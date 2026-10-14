package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public record DeferralScheduleInterestRateRangeRule(double min, double max) implements DeferralScheduleRule {
    @Override
    public List<String> check(DeferralSchedule item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
