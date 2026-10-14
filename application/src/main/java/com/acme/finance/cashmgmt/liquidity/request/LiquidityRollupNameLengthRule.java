package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.List;

public record LiquidityRollupNameLengthRule(int maxLength) implements LiquidityRollupRule {
    @Override
    public List<String> check(LiquidityRollup item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
