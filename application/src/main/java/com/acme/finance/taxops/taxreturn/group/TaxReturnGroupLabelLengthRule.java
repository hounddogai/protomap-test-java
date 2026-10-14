package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnGroupLabelLengthRule(int maxLength) implements TaxReturnGroupRule {
    @Override
    public List<String> check(TaxReturnGroup item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
