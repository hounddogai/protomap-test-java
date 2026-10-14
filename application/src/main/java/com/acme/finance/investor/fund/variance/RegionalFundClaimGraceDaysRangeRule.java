package com.acme.finance.investor.fund.variance;

import java.util.ArrayList;
import java.util.List;

public record RegionalFundClaimGraceDaysRangeRule(int min, int max) implements RegionalFundClaimRule {
    @Override
    public List<String> check(RegionalFundClaim item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
