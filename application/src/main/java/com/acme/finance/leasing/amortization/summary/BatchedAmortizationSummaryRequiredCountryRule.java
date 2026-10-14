package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.List;

public record BatchedAmortizationSummaryRequiredCountryRule(String message) implements BatchedAmortizationSummaryRule {
    @Override
    public List<String> check(BatchedAmortizationSummary item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
