package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLiquidityProfileNameLengthRule(int maxLength) implements ScheduledLiquidityProfileRule {
    @Override
    public List<String> check(ScheduledLiquidityProfile item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
