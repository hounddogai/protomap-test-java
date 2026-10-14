package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public record LiquidityAdjustmentLabelLengthRule(int maxLength) implements LiquidityAdjustmentRule {
    @Override
    public List<String> check(LiquidityAdjustment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
