package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public record PendingLiquidityPolicyRequiredChecksumRule(String message) implements PendingLiquidityPolicyRule {
    @Override
    public List<String> check(PendingLiquidityPolicy item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
