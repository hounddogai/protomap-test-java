package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public record WeightedNavEntryTaxRateRangeRule(double min, double max) implements WeightedNavEntryRule {
    @Override
    public List<String> check(WeightedNavEntry item) {
        double value = item.getTaxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tax rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tax rate %s is above %s", value, max));
        }
        return problems;
    }
}
