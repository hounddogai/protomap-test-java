package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualPreferenceRequiredLabelRule(String message) implements LegacyAccrualPreferenceRule {
    @Override
    public List<String> check(LegacyAccrualPreference item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
