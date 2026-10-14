package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.List;

public record LenientLiquidityScheduleRequiredDescriptionRule(String message) implements LenientLiquidityScheduleRule {
    @Override
    public List<String> check(LenientLiquiditySchedule item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
