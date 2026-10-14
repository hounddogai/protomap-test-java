package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public record LiquidityPolicyRequiredPhoneRule(String message) implements LiquidityPolicyRule {
    @Override
    public List<String> check(LiquidityPolicy item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
