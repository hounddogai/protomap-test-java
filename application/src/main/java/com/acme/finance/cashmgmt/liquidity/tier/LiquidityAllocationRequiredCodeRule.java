package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;

public record LiquidityAllocationRequiredCodeRule(String message) implements LiquidityAllocationRule {
    @Override
    public List<String> check(LiquidityAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
