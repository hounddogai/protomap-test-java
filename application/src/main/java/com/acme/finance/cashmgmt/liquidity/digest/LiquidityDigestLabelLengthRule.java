package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;

public record LiquidityDigestLabelLengthRule(int maxLength) implements LiquidityDigestRule {
    @Override
    public List<String> check(LiquidityDigest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
