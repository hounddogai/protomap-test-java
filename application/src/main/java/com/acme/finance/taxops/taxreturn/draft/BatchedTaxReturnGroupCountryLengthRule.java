package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record BatchedTaxReturnGroupCountryLengthRule(int maxLength) implements BatchedTaxReturnGroupRule {
    @Override
    public List<String> check(BatchedTaxReturnGroup item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
