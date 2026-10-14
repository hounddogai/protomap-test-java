package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public record BillingQuotaRequiredCodeRule(String message) implements BillingQuotaRule {
    @Override
    public List<String> check(BillingQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
