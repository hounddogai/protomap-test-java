package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.ArrayList;
import java.util.List;

public record LiquidityMilestoneTitleLengthRule(int maxLength) implements LiquidityMilestoneRule {
    @Override
    public List<String> check(LiquidityMilestone item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
