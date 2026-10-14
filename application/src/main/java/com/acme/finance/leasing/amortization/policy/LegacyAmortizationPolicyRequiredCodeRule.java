package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record LegacyAmortizationPolicyRequiredCodeRule(String message) implements LegacyAmortizationPolicyRule {
    @Override
    public List<String> check(LegacyAmortizationPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
