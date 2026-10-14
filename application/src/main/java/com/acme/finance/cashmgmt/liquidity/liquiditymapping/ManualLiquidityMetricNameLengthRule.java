package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public record ManualLiquidityMetricNameLengthRule(int maxLength) implements ManualLiquidityMetricRule {
    @Override
    public List<String> check(ManualLiquidityMetric item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
