package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityRequestCodeLengthRule(int maxLength) implements SeasonalLiquidityRequestRule {
    @Override
    public List<String> check(SeasonalLiquidityRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
