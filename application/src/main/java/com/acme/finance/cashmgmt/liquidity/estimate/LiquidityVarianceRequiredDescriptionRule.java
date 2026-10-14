package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.ArrayList;
import java.util.List;

public record LiquidityVarianceRequiredDescriptionRule(String message) implements LiquidityVarianceRule {
    @Override
    public List<String> check(LiquidityVariance item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
