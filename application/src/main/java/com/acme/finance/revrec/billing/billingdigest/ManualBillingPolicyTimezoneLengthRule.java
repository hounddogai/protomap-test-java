package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;

public record ManualBillingPolicyTimezoneLengthRule(int maxLength) implements ManualBillingPolicyRule {
    @Override
    public List<String> check(ManualBillingPolicy item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
