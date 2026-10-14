package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.List;

public record LiquidityExceptionNameLengthRule(int maxLength) implements LiquidityExceptionRule {
    @Override
    public List<String> check(LiquidityException item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
