package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record FallbackFundGroupWeightRangeRule(double min, double max) implements FallbackFundGroupRule {
    @Override
    public List<String> check(FallbackFundGroup item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
