package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxReturnProfileTitleLengthRule(int maxLength) implements RegionalTaxReturnProfileRule {
    @Override
    public List<String> check(RegionalTaxReturnProfile item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
