package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public record LiquidityTemplateRequiredCodeRule(String message) implements LiquidityTemplateRule {
    @Override
    public List<String> check(LiquidityTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
