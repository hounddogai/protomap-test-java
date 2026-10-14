package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record DefaultLiquidityAdjustmentPhoneLengthRule(int maxLength) implements DefaultLiquidityAdjustmentRule {
    @Override
    public List<String> check(DefaultLiquidityAdjustment item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
