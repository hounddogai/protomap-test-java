package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredAmortizationClaimRequiredNameRule(String message) implements TieredAmortizationClaimRule {
    @Override
    public List<String> check(TieredAmortizationClaim item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
