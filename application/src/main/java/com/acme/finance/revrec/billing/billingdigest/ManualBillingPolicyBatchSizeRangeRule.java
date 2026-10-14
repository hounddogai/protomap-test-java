package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;

public record ManualBillingPolicyBatchSizeRangeRule(int min, int max) implements ManualBillingPolicyRule {
    @Override
    public List<String> check(ManualBillingPolicy item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
