package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record FilingPreferenceCountryLengthRule(int maxLength) implements FilingPreferenceRule {
    @Override
    public List<String> check(FilingPreference item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
