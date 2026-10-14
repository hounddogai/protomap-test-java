package com.acme.finance.leasing.amortization.exception;

import java.util.ArrayList;
import java.util.List;

public record LenientAmortizationSummaryRequiredCodeRule(String message) implements LenientAmortizationSummaryRule {
    @Override
    public List<String> check(LenientAmortizationSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
