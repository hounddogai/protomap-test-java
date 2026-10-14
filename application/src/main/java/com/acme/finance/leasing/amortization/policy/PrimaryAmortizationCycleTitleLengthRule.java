package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAmortizationCycleTitleLengthRule(int maxLength) implements PrimaryAmortizationCycleRule {
    @Override
    public List<String> check(PrimaryAmortizationCycle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
