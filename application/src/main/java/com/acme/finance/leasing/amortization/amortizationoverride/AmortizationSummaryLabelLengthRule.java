package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;

public record AmortizationSummaryLabelLengthRule(int maxLength) implements AmortizationSummaryRule {
    @Override
    public List<String> check(AmortizationSummary item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
