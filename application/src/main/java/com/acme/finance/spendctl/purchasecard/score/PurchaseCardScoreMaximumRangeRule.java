package com.acme.finance.spendctl.purchasecard.score;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardScoreMaximumRangeRule(double min, double max) implements PurchaseCardScoreRule {
    @Override
    public List<String> check(PurchaseCardScore item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
