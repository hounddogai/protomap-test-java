package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record DefaultLiquidityAdjustmentRequiredPhoneRule(String message) implements DefaultLiquidityAdjustmentRule {
    @Override
    public List<String> check(DefaultLiquidityAdjustment item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
