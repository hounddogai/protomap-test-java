package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record FallbackFundGroupQuantityRangeRule(int min, int max) implements FallbackFundGroupRule {
    @Override
    public List<String> check(FallbackFundGroup item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
