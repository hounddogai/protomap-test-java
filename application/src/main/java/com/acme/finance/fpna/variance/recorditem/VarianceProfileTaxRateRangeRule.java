package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.List;

public record VarianceProfileTaxRateRangeRule(double min, double max) implements VarianceProfileRule {
    @Override
    public List<String> check(VarianceProfile item) {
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
