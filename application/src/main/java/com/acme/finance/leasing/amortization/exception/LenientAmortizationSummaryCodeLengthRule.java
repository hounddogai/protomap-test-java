package com.acme.finance.leasing.amortization.exception;

import java.util.ArrayList;
import java.util.List;

public record LenientAmortizationSummaryCodeLengthRule(int maxLength) implements LenientAmortizationSummaryRule {
    @Override
    public List<String> check(LenientAmortizationSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
