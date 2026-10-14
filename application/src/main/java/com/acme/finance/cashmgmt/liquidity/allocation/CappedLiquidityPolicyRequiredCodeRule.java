package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityPolicyRequiredCodeRule(String message) implements CappedLiquidityPolicyRule {
    @Override
    public List<String> check(CappedLiquidityPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
