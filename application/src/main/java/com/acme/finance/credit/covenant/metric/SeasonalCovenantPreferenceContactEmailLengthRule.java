package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCovenantPreferenceContactEmailLengthRule(
        int maxLength) implements SeasonalCovenantPreferenceRule {
    @Override
    public List<String> check(SeasonalCovenantPreference item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
