package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record GlobalFundVarianceQuantityRangeRule(int min, int max) implements GlobalFundVarianceRule {
    @Override
    public List<String> check(GlobalFundVariance item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
