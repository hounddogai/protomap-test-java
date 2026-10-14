package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.List;

public record LiquidityMappingRequiredCodeRule(String message) implements LiquidityMappingRule {
    @Override
    public List<String> check(LiquidityMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
