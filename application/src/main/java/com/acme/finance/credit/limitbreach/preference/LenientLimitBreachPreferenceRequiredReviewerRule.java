package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.List;

public record LenientLimitBreachPreferenceRequiredReviewerRule(
        String message) implements LenientLimitBreachPreferenceRule {
    @Override
    public List<String> check(LenientLimitBreachPreference item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
