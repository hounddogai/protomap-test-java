package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record DefaultLiquidityRollupRequiredCodeRule(String message) implements DefaultLiquidityRollupRule {
    @Override
    public List<String> check(DefaultLiquidityRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
