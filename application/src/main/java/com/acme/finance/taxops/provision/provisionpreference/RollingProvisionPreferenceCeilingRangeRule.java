package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;

public record RollingProvisionPreferenceCeilingRangeRule(
        double min,
        double max) implements RollingProvisionPreferenceRule {
    @Override
    public List<String> check(RollingProvisionPreference item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
