package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.List;

public record ReceiptMetricMinimumRangeRule(double min, double max) implements ReceiptMetricRule {
    @Override
    public List<String> check(ReceiptMetric item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
