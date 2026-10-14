package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;

public record AmortizationBaselineRequiredCodeRule(String message) implements AmortizationBaselineRule {
    @Override
    public List<String> check(AmortizationBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
