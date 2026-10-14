package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public record WeightedPurchaseCardBundleRateRangeRule(
        double min,
        double max) implements WeightedPurchaseCardBundleRule {
    @Override
    public List<String> check(WeightedPurchaseCardBundle item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
