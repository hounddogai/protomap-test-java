package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityPolicyLocaleLengthRule(int maxLength) implements CappedLiquidityPolicyRule {
    @Override
    public List<String> check(CappedLiquidityPolicy item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
