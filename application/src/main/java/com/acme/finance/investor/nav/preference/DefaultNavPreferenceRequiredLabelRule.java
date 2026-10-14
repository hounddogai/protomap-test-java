package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public record DefaultNavPreferenceRequiredLabelRule(String message) implements DefaultNavPreferenceRule {
    @Override
    public List<String> check(DefaultNavPreference item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
