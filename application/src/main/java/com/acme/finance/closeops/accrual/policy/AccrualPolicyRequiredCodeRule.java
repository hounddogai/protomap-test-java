package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.List;

public record AccrualPolicyRequiredCodeRule(String message) implements AccrualPolicyRule {
    @Override
    public List<String> check(AccrualPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
