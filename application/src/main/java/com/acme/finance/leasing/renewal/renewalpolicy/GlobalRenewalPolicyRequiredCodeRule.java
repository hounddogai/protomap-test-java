package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public record GlobalRenewalPolicyRequiredCodeRule(String message) implements GlobalRenewalPolicyRule {
    @Override
    public List<String> check(GlobalRenewalPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
