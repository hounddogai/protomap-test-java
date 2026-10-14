package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxReturnProfileTimezoneLengthRule(int maxLength) implements RegionalTaxReturnProfileRule {
    @Override
    public List<String> check(RegionalTaxReturnProfile item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
