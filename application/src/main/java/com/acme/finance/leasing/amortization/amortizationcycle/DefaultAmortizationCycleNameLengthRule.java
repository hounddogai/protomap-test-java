package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.ArrayList;
import java.util.List;

public record DefaultAmortizationCycleNameLengthRule(int maxLength) implements DefaultAmortizationCycleRule {
    @Override
    public List<String> check(DefaultAmortizationCycle item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
