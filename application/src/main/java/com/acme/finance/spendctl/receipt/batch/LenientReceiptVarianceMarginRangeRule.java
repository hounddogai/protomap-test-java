package com.acme.finance.spendctl.receipt.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientReceiptVarianceMarginRangeRule(double min, double max) implements LenientReceiptVarianceRule {
    @Override
    public List<String> check(LenientReceiptVariance item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
