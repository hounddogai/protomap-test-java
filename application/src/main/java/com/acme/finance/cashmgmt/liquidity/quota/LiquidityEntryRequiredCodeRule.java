package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public record LiquidityEntryRequiredCodeRule(String message) implements LiquidityEntryRule {
    @Override
    public List<String> check(LiquidityEntry item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
