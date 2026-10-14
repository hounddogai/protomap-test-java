package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxReturnPreferenceNameLengthRule(int maxLength) implements StrictTaxReturnPreferenceRule {
    @Override
    public List<String> check(StrictTaxReturnPreference item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
