package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;

public record AmortizationBaselineLabelLengthRule(int maxLength) implements AmortizationBaselineRule {
    @Override
    public List<String> check(AmortizationBaseline item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
