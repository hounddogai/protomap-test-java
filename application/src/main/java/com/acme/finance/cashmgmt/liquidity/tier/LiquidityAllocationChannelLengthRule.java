package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;

public record LiquidityAllocationChannelLengthRule(int maxLength) implements LiquidityAllocationRule {
    @Override
    public List<String> check(LiquidityAllocation item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
