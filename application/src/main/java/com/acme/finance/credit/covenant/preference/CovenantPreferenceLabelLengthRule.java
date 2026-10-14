package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public record CovenantPreferenceLabelLengthRule(int maxLength) implements CovenantPreferenceRule {
    @Override
    public List<String> check(CovenantPreference item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
