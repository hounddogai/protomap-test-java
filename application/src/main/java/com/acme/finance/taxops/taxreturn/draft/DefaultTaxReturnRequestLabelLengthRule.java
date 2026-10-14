package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxReturnRequestLabelLengthRule(int maxLength) implements DefaultTaxReturnRequestRule {
    @Override
    public List<String> check(DefaultTaxReturnRequest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
