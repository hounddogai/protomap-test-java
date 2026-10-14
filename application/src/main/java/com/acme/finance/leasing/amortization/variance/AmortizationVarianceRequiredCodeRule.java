package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public record AmortizationVarianceRequiredCodeRule(String message) implements AmortizationVarianceRule {
    @Override
    public List<String> check(AmortizationVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
