package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.List;

public record LenientLimitBreachPreferenceLabelLengthRule(int maxLength) implements LenientLimitBreachPreferenceRule {
    @Override
    public List<String> check(LenientLimitBreachPreference item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
