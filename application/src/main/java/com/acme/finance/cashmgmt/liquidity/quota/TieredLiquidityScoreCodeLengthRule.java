package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public record TieredLiquidityScoreCodeLengthRule(int maxLength) implements TieredLiquidityScoreRule {
    @Override
    public List<String> check(TieredLiquidityScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
