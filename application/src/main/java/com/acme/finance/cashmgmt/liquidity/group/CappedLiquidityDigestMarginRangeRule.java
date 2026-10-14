package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityDigestMarginRangeRule(double min, double max) implements CappedLiquidityDigestRule {
    @Override
    public List<String> check(CappedLiquidityDigest item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
