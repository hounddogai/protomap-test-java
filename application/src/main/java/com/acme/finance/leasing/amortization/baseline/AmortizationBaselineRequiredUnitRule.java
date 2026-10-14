package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;

public record AmortizationBaselineRequiredUnitRule(String message) implements AmortizationBaselineRule {
    @Override
    public List<String> check(AmortizationBaseline item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
