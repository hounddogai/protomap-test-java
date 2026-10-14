package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityVarianceCodeLengthRule(int maxLength) implements CappedLiquidityVarianceRule {
    @Override
    public List<String> check(CappedLiquidityVariance item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
