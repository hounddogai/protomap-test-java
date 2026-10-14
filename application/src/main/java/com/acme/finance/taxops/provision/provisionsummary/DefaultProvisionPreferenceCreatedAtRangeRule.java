package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public record DefaultProvisionPreferenceCreatedAtRangeRule(int min, int max) implements DefaultProvisionPreferenceRule {
    @Override
    public List<String> check(DefaultProvisionPreference item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
