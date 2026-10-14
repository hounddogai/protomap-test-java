package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public record LiquidityEntryRequiredCurrencyRule(String message) implements LiquidityEntryRule {
    @Override
    public List<String> check(LiquidityEntry item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
