package com.acme.finance.taxops.filing.filingclaim;

import java.util.ArrayList;
import java.util.List;

public record FilingPreferenceRequiredNameRule(String message) implements FilingPreferenceRule {
    @Override
    public List<String> check(FilingPreference item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
