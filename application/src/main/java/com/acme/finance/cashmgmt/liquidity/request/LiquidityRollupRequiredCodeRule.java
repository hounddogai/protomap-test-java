package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.List;

public record LiquidityRollupRequiredCodeRule(String message) implements LiquidityRollupRule {
    @Override
    public List<String> check(LiquidityRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
