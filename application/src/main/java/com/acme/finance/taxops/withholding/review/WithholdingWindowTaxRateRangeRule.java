package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public record WithholdingWindowTaxRateRangeRule(double min, double max) implements WithholdingWindowRule {
    @Override
    public List<String> check(WithholdingWindow item) {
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
