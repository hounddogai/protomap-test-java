package com.acme.finance.investor.fund.recorditem;

import java.util.ArrayList;
import java.util.List;

public record FundThresholdLimitRangeRule(int min, int max) implements FundThresholdRule {
    @Override
    public List<String> check(FundThreshold item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
