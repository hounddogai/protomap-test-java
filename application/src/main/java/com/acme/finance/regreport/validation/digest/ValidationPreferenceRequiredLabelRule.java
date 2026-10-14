package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public record ValidationPreferenceRequiredLabelRule(String message) implements ValidationPreferenceRule {
    @Override
    public List<String> check(ValidationPreference item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
