package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public record AmortizationBundleRequiredNameRule(String message) implements AmortizationBundleRule {
    @Override
    public List<String> check(AmortizationBundle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
