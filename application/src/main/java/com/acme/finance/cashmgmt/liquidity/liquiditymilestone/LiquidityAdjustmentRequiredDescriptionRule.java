package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public record LiquidityAdjustmentRequiredDescriptionRule(String message) implements LiquidityAdjustmentRule {
    @Override
    public List<String> check(LiquidityAdjustment item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
