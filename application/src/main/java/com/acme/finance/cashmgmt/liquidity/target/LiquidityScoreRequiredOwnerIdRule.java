package com.acme.finance.cashmgmt.liquidity.target;

import java.util.ArrayList;
import java.util.List;

public record LiquidityScoreRequiredOwnerIdRule(String message) implements LiquidityScoreRule {
    @Override
    public List<String> check(LiquidityScore item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
