package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public record LiquidityAdjustmentCodeLengthRule(int maxLength) implements LiquidityAdjustmentRule {
    @Override
    public List<String> check(LiquidityAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
