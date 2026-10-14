package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityMetricTenorDaysRangeRule(int min, int max) implements SeasonalLiquidityMetricRule {
    @Override
    public List<String> check(SeasonalLiquidityMetric item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
