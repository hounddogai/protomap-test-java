package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.List;

public record AmortizationPolicyRequiredCodeRule(String message) implements AmortizationPolicyRule {
    @Override
    public List<String> check(AmortizationPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
