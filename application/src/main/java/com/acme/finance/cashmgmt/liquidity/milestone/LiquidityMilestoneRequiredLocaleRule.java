package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.ArrayList;
import java.util.List;

public record LiquidityMilestoneRequiredLocaleRule(String message) implements LiquidityMilestoneRule {
    @Override
    public List<String> check(LiquidityMilestone item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
