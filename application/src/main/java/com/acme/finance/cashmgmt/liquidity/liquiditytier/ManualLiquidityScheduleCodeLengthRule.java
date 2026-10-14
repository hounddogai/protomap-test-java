package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import java.util.ArrayList;
import java.util.List;

public record ManualLiquidityScheduleCodeLengthRule(int maxLength) implements ManualLiquidityScheduleRule {
    @Override
    public List<String> check(ManualLiquiditySchedule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
