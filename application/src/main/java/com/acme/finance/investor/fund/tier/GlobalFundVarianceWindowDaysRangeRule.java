package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record GlobalFundVarianceWindowDaysRangeRule(int min, int max) implements GlobalFundVarianceRule {
    @Override
    public List<String> check(GlobalFundVariance item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
