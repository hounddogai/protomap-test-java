package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public record LegacyLiquidityThresholdLabelLengthRule(int maxLength) implements LegacyLiquidityThresholdRule {
    @Override
    public List<String> check(LegacyLiquidityThreshold item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
