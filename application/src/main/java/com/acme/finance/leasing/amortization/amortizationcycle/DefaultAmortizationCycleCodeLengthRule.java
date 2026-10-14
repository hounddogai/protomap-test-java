package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.ArrayList;
import java.util.List;

public record DefaultAmortizationCycleCodeLengthRule(int maxLength) implements DefaultAmortizationCycleRule {
    @Override
    public List<String> check(DefaultAmortizationCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
