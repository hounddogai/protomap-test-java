package com.acme.finance.cashmgmt.liquidity.budget;

import java.util.ArrayList;
import java.util.List;

public record LiquidityScheduleNameLengthRule(int maxLength) implements LiquidityScheduleRule {
    @Override
    public List<String> check(LiquiditySchedule item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
