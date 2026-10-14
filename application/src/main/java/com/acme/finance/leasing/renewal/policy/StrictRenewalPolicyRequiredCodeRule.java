package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.List;

public record StrictRenewalPolicyRequiredCodeRule(String message) implements StrictRenewalPolicyRule {
    @Override
    public List<String> check(StrictRenewalPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
