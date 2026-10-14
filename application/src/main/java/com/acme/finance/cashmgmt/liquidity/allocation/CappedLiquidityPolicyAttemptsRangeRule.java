package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityPolicyAttemptsRangeRule(int min, int max) implements CappedLiquidityPolicyRule {
    @Override
    public List<String> check(CappedLiquidityPolicy item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
