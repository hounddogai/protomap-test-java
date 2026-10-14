package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public record LegacyLiquidityAllocationContactEmailLengthRule(int maxLength) implements LegacyLiquidityAllocationRule {
    @Override
    public List<String> check(LegacyLiquidityAllocation item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
