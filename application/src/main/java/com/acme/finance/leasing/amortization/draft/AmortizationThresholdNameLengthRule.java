package com.acme.finance.leasing.amortization.draft;

import java.util.ArrayList;
import java.util.List;

public record AmortizationThresholdNameLengthRule(int maxLength) implements AmortizationThresholdRule {
    @Override
    public List<String> check(AmortizationThreshold item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
