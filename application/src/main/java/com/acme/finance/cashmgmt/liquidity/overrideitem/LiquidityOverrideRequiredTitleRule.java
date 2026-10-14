package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record LiquidityOverrideRequiredTitleRule(String message) implements LiquidityOverrideRule {
    @Override
    public List<String> check(LiquidityOverride item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
