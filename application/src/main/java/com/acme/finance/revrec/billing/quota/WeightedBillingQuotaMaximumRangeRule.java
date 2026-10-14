package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public record WeightedBillingQuotaMaximumRangeRule(double min, double max) implements WeightedBillingQuotaRule {
    @Override
    public List<String> check(WeightedBillingQuota item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
