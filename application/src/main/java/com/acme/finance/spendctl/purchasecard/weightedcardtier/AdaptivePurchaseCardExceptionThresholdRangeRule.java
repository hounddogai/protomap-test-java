package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePurchaseCardExceptionThresholdRangeRule(
        double min,
        double max) implements AdaptivePurchaseCardExceptionRule {
    @Override
    public List<String> check(AdaptivePurchaseCardException item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
