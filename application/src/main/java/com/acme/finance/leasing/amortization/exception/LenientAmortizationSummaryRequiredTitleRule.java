package com.acme.finance.leasing.amortization.exception;

import java.util.ArrayList;
import java.util.List;

public record LenientAmortizationSummaryRequiredTitleRule(String message) implements LenientAmortizationSummaryRule {
    @Override
    public List<String> check(LenientAmortizationSummary item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
