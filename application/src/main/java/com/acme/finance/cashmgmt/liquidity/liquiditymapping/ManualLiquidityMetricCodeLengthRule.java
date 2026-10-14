package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public record ManualLiquidityMetricCodeLengthRule(int maxLength) implements ManualLiquidityMetricRule {
    @Override
    public List<String> check(ManualLiquidityMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
