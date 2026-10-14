package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnBatchAmountRangeRule(double min, double max) implements TaxReturnBatchRule {
    @Override
    public List<String> check(TaxReturnBatch item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
