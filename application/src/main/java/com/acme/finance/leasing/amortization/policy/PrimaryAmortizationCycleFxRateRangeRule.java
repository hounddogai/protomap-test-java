package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAmortizationCycleFxRateRangeRule(double min, double max) implements PrimaryAmortizationCycleRule {
    @Override
    public List<String> check(PrimaryAmortizationCycle item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
