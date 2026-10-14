package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record LegacyAmortizationPolicyCodeLengthRule(int maxLength) implements LegacyAmortizationPolicyRule {
    @Override
    public List<String> check(LegacyAmortizationPolicy item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
