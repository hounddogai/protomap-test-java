package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record WeightedBillingSegmentBudgetRangeRule(double min, double max) implements WeightedBillingSegmentRule {
    @Override
    public List<String> check(WeightedBillingSegment item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
