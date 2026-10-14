package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.List;

public record BatchedAmortizationSummaryLabelLengthRule(int maxLength) implements BatchedAmortizationSummaryRule {
    @Override
    public List<String> check(BatchedAmortizationSummary item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
