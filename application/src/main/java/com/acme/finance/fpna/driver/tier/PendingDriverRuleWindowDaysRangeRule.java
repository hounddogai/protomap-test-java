package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverRuleWindowDaysRangeRule(int min, int max) implements PendingDriverRuleRule {
    @Override
    public List<String> check(PendingDriverRule item) {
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
