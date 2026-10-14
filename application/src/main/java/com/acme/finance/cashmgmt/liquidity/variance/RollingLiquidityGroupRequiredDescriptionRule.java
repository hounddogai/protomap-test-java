package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record RollingLiquidityGroupRequiredDescriptionRule(String message) implements RollingLiquidityGroupRule {
    @Override
    public List<String> check(RollingLiquidityGroup item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
