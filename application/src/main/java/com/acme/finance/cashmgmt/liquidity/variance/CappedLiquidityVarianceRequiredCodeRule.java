package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityVarianceRequiredCodeRule(String message) implements CappedLiquidityVarianceRule {
    @Override
    public List<String> check(CappedLiquidityVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
