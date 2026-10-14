package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record GlobalAmortizationOverrideTitleLengthRule(int maxLength) implements GlobalAmortizationOverrideRule {
    @Override
    public List<String> check(GlobalAmortizationOverride item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
