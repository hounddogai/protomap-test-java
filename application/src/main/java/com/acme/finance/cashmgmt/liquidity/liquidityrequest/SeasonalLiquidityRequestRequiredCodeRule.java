package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityRequestRequiredCodeRule(String message) implements SeasonalLiquidityRequestRule {
    @Override
    public List<String> check(SeasonalLiquidityRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
