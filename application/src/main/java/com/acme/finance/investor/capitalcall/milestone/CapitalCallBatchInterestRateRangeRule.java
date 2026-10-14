package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallBatchInterestRateRangeRule(double min, double max) implements CapitalCallBatchRule {
    @Override
    public List<String> check(CapitalCallBatch item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
