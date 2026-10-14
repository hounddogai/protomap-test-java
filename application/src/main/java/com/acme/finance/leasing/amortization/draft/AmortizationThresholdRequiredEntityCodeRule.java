package com.acme.finance.leasing.amortization.draft;

import java.util.ArrayList;
import java.util.List;

public record AmortizationThresholdRequiredEntityCodeRule(String message) implements AmortizationThresholdRule {
    @Override
    public List<String> check(AmortizationThreshold item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
