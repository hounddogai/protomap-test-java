package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public record GlobalPurchaseCardMetricRequiredCodeRule(String message) implements GlobalPurchaseCardMetricRule {
    @Override
    public List<String> check(GlobalPurchaseCardMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
