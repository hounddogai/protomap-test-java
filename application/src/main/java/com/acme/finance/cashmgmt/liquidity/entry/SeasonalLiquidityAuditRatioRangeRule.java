package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityAuditRatioRangeRule(double min, double max) implements SeasonalLiquidityAuditRule {
    @Override
    public List<String> check(SeasonalLiquidityAudit item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
