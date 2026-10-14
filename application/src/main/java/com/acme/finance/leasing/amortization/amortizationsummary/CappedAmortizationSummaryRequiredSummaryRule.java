package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public record CappedAmortizationSummaryRequiredSummaryRule(String message) implements CappedAmortizationSummaryRule {
    @Override
    public List<String> check(CappedAmortizationSummary item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
