package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.List;

public record WeightedLiquidityProfileRequiredCounterpartyRule(String message) implements WeightedLiquidityProfileRule {
    @Override
    public List<String> check(WeightedLiquidityProfile item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
