package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.Map;

public record NameLenientLiquidityScheduleAdjuster(
        Map<String, Double> factors) implements LenientLiquidityScheduleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LenientLiquiditySchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
