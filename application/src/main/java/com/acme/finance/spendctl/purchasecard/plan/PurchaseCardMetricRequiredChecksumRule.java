package com.acme.finance.spendctl.purchasecard.plan;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardMetricRequiredChecksumRule(String message) implements PurchaseCardMetricRule {
    @Override
    public List<String> check(PurchaseCardMetric item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
