package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public record CappedPurchaseCardMetricRequiredSourceRule(String message) implements CappedPurchaseCardMetricRule {
    @Override
    public List<String> check(CappedPurchaseCardMetric item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
