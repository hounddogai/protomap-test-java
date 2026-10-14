package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.List;

public record RollingNexusPreferenceLabelLengthRule(int maxLength) implements RollingNexusPreferenceRule {
    @Override
    public List<String> check(RollingNexusPreference item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
