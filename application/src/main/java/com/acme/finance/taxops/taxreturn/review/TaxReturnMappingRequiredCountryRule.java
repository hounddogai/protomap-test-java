package com.acme.finance.taxops.taxreturn.review;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnMappingRequiredCountryRule(String message) implements TaxReturnMappingRule {
    @Override
    public List<String> check(TaxReturnMapping item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
