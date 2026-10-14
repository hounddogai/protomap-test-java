package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityDigestTitleLengthRule(int maxLength) implements CappedLiquidityDigestRule {
    @Override
    public List<String> check(CappedLiquidityDigest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
