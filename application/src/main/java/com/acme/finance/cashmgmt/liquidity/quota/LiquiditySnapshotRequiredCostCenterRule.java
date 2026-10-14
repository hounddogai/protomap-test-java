package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public record LiquiditySnapshotRequiredCostCenterRule(String message) implements LiquiditySnapshotRule {
    @Override
    public List<String> check(LiquiditySnapshot item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
