package com.acme.finance.taxops.taxreturn.review;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnMappingCountryLengthRule(int maxLength) implements TaxReturnMappingRule {
    @Override
    public List<String> check(TaxReturnMapping item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
