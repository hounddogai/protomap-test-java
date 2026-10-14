package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public record BillingQuotaVersionRangeRule(int min, int max) implements BillingQuotaRule {
    @Override
    public List<String> check(BillingQuota item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
