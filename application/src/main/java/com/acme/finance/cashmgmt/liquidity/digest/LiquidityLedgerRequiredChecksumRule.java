package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;

public record LiquidityLedgerRequiredChecksumRule(String message) implements LiquidityLedgerRule {
    @Override
    public List<String> check(LiquidityLedger item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
