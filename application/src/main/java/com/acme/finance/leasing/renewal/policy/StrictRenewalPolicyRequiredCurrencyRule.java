package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.List;

public record StrictRenewalPolicyRequiredCurrencyRule(String message) implements StrictRenewalPolicyRule {
    @Override
    public List<String> check(StrictRenewalPolicy item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
