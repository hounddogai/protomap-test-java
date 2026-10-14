package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.List;

public record StrictAccrualSummaryInterestRateRangeRule(double min, double max) implements StrictAccrualSummaryRule {
    @Override
    public List<String> check(StrictAccrualSummary item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
