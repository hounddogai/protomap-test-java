package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityPolicyRequiredLedgerCodeRule(String message) implements CappedLiquidityPolicyRule {
    @Override
    public List<String> check(CappedLiquidityPolicy item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
