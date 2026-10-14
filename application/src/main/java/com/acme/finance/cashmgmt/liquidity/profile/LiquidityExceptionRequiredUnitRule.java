package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.List;

public record LiquidityExceptionRequiredUnitRule(String message) implements LiquidityExceptionRule {
    @Override
    public List<String> check(LiquidityException item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
