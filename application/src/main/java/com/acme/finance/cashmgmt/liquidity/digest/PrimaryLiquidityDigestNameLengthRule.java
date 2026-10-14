package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLiquidityDigestNameLengthRule(int maxLength) implements PrimaryLiquidityDigestRule {
    @Override
    public List<String> check(PrimaryLiquidityDigest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
