package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record NavPreferenceRequiredLabelRule(String message) implements NavPreferenceRule {
    @Override
    public List<String> check(NavPreference item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
