package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.ArrayList;
import java.util.List;

public record LiquidityRuleRequiredCodeRule(String message) implements LiquidityRuleRule {
    @Override
    public List<String> check(LiquidityRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
