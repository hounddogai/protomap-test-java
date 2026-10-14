package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public record BillingBundleRequiredCodeRule(String message) implements BillingBundleRule {
    @Override
    public List<String> check(BillingBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
