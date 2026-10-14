package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record DefaultLiquidityRollupRequiredTitleRule(String message) implements DefaultLiquidityRollupRule {
    @Override
    public List<String> check(DefaultLiquidityRollup item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
