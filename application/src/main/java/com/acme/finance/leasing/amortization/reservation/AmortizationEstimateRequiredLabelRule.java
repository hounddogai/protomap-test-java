package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record AmortizationEstimateRequiredLabelRule(String message) implements AmortizationEstimateRule {
    @Override
    public List<String> check(AmortizationEstimate item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
