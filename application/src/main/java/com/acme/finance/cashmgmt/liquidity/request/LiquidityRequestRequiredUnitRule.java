package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.List;

public record LiquidityRequestRequiredUnitRule(String message) implements LiquidityRequestRule {
    @Override
    public List<String> check(LiquidityRequest item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
