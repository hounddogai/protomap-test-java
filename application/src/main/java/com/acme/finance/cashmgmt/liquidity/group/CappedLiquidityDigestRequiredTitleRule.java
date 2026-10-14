package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityDigestRequiredTitleRule(String message) implements CappedLiquidityDigestRule {
    @Override
    public List<String> check(CappedLiquidityDigest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
