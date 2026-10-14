package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public record DefaultReceiptCycleCostRangeRule(double min, double max) implements DefaultReceiptCycleRule {
    @Override
    public List<String> check(DefaultReceiptCycle item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
