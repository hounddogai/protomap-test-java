package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.ArrayList;
import java.util.List;

public record LiquidityVarianceCodeLengthRule(int maxLength) implements LiquidityVarianceRule {
    @Override
    public List<String> check(LiquidityVariance item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
