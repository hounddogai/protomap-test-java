package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.ArrayList;
import java.util.List;

public record LiquidityCycleValueDateRangeRule(int min, int max) implements LiquidityCycleRule {
    @Override
    public List<String> check(LiquidityCycle item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
