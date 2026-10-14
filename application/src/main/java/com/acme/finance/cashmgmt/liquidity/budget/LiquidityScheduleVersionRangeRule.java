package com.acme.finance.cashmgmt.liquidity.budget;

import java.util.ArrayList;
import java.util.List;

public record LiquidityScheduleVersionRangeRule(int min, int max) implements LiquidityScheduleRule {
    @Override
    public List<String> check(LiquiditySchedule item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
