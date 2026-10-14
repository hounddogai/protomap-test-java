package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record LiquidityOverrideRequiredCounterpartyRule(String message) implements LiquidityOverrideRule {
    @Override
    public List<String> check(LiquidityOverride item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
