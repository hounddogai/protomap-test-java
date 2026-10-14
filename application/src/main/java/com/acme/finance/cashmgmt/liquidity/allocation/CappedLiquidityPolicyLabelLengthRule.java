package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityPolicyLabelLengthRule(int maxLength) implements CappedLiquidityPolicyRule {
    @Override
    public List<String> check(CappedLiquidityPolicy item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
