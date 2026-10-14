package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.List;

public record LenientLiquidityScheduleMarginRangeRule(double min, double max) implements LenientLiquidityScheduleRule {
    @Override
    public List<String> check(LenientLiquiditySchedule item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
