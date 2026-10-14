package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public record LiquidityGroupRequiredTitleRule(String message) implements LiquidityGroupRule {
    @Override
    public List<String> check(LiquidityGroup item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
