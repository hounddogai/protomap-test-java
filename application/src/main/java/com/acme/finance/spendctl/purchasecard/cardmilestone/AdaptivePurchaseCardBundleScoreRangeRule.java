package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePurchaseCardBundleScoreRangeRule(
        double min,
        double max) implements AdaptivePurchaseCardBundleRule {
    @Override
    public List<String> check(AdaptivePurchaseCardBundle item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
