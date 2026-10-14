package com.acme.finance.taxops.taxreturn.review;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnMappingVersionRangeRule(int min, int max) implements TaxReturnMappingRule {
    @Override
    public List<String> check(TaxReturnMapping item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
