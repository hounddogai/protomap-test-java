package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public record LegacyLiquidityAllocationRequiredTitleRule(String message) implements LegacyLiquidityAllocationRule {
    @Override
    public List<String> check(LegacyLiquidityAllocation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
