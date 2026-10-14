package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityRequestDescriptionLengthRule(int maxLength) implements SeasonalLiquidityRequestRule {
    @Override
    public List<String> check(SeasonalLiquidityRequest item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
