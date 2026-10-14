package com.acme.finance.fpna.variance.preference;

import java.util.ArrayList;
import java.util.List;

public record VariancePreferenceRequiredContactEmailRule(String message) implements VariancePreferenceRule {
    @Override
    public List<String> check(VariancePreference item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
