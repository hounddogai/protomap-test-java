package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public record NexusPreferenceLabelLengthRule(int maxLength) implements NexusPreferenceRule {
    @Override
    public List<String> check(NexusPreference item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
