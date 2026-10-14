package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.List;

public record LenientLiquidityScheduleValueDateRangeRule(int min, int max) implements LenientLiquidityScheduleRule {
    @Override
    public List<String> check(LenientLiquiditySchedule item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
