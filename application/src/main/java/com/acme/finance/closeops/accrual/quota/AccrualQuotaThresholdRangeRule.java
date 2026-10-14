package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record AccrualQuotaThresholdRangeRule(double min, double max) implements AccrualQuotaRule {
    @Override
    public List<String> check(AccrualQuota item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
