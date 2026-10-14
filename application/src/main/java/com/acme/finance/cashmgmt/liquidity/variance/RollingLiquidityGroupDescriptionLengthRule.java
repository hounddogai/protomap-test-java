package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record RollingLiquidityGroupDescriptionLengthRule(int maxLength) implements RollingLiquidityGroupRule {
    @Override
    public List<String> check(RollingLiquidityGroup item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
