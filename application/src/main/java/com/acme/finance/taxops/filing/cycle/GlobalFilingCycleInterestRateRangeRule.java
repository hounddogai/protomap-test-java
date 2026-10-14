package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingCycleInterestRateRangeRule(double min, double max) implements GlobalFilingCycleRule {
    @Override
    public List<String> check(GlobalFilingCycle item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
