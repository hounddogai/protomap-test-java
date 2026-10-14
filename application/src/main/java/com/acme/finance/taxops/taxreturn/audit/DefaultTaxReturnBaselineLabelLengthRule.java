package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxReturnBaselineLabelLengthRule(int maxLength) implements DefaultTaxReturnBaselineRule {
    @Override
    public List<String> check(DefaultTaxReturnBaseline item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
