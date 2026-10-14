package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public record LiquiditySummaryRequiredTitleRule(String message) implements LiquiditySummaryRule {
    @Override
    public List<String> check(LiquiditySummary item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
