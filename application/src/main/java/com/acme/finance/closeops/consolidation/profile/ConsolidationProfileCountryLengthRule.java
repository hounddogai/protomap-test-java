package com.acme.finance.closeops.consolidation.profile;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationProfileCountryLengthRule(int maxLength) implements ConsolidationProfileRule {
    @Override
    public List<String> check(ConsolidationProfile item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
