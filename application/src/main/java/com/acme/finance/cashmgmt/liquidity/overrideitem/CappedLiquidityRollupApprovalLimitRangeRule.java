package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityRollupApprovalLimitRangeRule(double min, double max) implements CappedLiquidityRollupRule {
    @Override
    public List<String> check(CappedLiquidityRollup item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
