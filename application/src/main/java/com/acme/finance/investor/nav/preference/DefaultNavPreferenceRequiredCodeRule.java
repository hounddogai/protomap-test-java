package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public record DefaultNavPreferenceRequiredCodeRule(String message) implements DefaultNavPreferenceRule {
    @Override
    public List<String> check(DefaultNavPreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
