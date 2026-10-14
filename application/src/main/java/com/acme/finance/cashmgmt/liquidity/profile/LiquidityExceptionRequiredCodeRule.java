package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.List;

public record LiquidityExceptionRequiredCodeRule(String message) implements LiquidityExceptionRule {
    @Override
    public List<String> check(LiquidityException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
