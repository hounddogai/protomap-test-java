package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.List;

public record AmortizationPolicyRequiredNameRule(String message) implements AmortizationPolicyRule {
    @Override
    public List<String> check(AmortizationPolicy item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
