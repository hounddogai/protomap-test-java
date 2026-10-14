package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationProfileCountryLengthRule(int maxLength) implements PrimaryConsolidationProfileRule {
    @Override
    public List<String> check(PrimaryConsolidationProfile item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
