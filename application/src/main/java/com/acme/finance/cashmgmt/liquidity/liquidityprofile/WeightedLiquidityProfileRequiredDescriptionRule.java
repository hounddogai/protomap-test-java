package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.List;

public record WeightedLiquidityProfileRequiredDescriptionRule(String message) implements WeightedLiquidityProfileRule {
    @Override
    public List<String> check(WeightedLiquidityProfile item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
