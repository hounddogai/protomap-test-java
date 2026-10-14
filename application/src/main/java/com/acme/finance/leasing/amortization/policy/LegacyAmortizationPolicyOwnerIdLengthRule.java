package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record LegacyAmortizationPolicyOwnerIdLengthRule(int maxLength) implements LegacyAmortizationPolicyRule {
    @Override
    public List<String> check(LegacyAmortizationPolicy item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
