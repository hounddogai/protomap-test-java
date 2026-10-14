package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitScheduleInterestRateRangeRule(double min, double max) implements SpendLimitScheduleRule {
    @Override
    public List<String> check(SpendLimitSchedule item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
