package com.acme.finance.leasing.amortization.draft;

import java.util.ArrayList;
import java.util.List;

public record AmortizationThresholdCodeLengthRule(int maxLength) implements AmortizationThresholdRule {
    @Override
    public List<String> check(AmortizationThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
