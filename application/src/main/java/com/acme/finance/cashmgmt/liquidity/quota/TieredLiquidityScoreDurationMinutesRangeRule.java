package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public record TieredLiquidityScoreDurationMinutesRangeRule(int min, int max) implements TieredLiquidityScoreRule {
    @Override
    public List<String> check(TieredLiquidityScore item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
