package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;

public record ManualBillingPolicyRequiredTimezoneRule(String message) implements ManualBillingPolicyRule {
    @Override
    public List<String> check(ManualBillingPolicy item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
