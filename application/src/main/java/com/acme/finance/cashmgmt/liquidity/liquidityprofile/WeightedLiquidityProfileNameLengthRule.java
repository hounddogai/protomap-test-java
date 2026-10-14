package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.List;

public record WeightedLiquidityProfileNameLengthRule(int maxLength) implements WeightedLiquidityProfileRule {
    @Override
    public List<String> check(WeightedLiquidityProfile item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
