package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public record RollingLiquidityEntryLocaleLengthRule(int maxLength) implements RollingLiquidityEntryRule {
    @Override
    public List<String> check(RollingLiquidityEntry item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
