package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.List;

public record LiquidityEntryWeightRangeRule(double min, double max) implements LiquidityEntryRule {
    @Override
    public List<String> check(LiquidityEntry item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
