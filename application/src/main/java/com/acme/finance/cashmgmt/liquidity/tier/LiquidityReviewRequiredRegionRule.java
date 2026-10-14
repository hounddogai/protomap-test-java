package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;

public record LiquidityReviewRequiredRegionRule(String message) implements LiquidityReviewRule {
    @Override
    public List<String> check(LiquidityReview item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
