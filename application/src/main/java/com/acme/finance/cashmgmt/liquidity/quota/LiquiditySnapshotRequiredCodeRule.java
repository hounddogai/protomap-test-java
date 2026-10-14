package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public record LiquiditySnapshotRequiredCodeRule(String message) implements LiquiditySnapshotRule {
    @Override
    public List<String> check(LiquiditySnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
