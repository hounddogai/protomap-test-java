package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public record LiquidityPolicyLocaleLengthRule(int maxLength) implements LiquidityPolicyRule {
    @Override
    public List<String> check(LiquidityPolicy item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
