package com.acme.finance.spendctl.purchasecard.plan;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardMetricRequiredLabelRule(String message) implements PurchaseCardMetricRule {
    @Override
    public List<String> check(PurchaseCardMetric item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
