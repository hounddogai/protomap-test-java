package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.List;

public record LenientLimitBreachPreferenceRequiredLabelRule(
        String message) implements LenientLimitBreachPreferenceRule {
    @Override
    public List<String> check(LenientLimitBreachPreference item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
