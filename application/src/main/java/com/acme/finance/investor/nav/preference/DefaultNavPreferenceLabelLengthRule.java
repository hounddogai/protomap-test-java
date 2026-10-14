package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public record DefaultNavPreferenceLabelLengthRule(int maxLength) implements DefaultNavPreferenceRule {
    @Override
    public List<String> check(DefaultNavPreference item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
