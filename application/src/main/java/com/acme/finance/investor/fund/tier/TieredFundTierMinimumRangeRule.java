package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredFundTierMinimumRangeRule(double min, double max) implements TieredFundTierRule {
    @Override
    public List<String> check(TieredFundTier item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
