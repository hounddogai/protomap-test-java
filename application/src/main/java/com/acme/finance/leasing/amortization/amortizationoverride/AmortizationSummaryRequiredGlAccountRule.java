package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;

public record AmortizationSummaryRequiredGlAccountRule(String message) implements AmortizationSummaryRule {
    @Override
    public List<String> check(AmortizationSummary item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
