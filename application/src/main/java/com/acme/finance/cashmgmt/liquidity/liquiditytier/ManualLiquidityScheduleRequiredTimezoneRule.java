package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import java.util.ArrayList;
import java.util.List;

public record ManualLiquidityScheduleRequiredTimezoneRule(String message) implements ManualLiquidityScheduleRule {
    @Override
    public List<String> check(ManualLiquiditySchedule item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
