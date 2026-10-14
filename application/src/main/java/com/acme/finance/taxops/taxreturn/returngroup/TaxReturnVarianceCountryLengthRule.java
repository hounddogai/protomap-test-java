package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnVarianceCountryLengthRule(int maxLength) implements TaxReturnVarianceRule {
    @Override
    public List<String> check(TaxReturnVariance item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
