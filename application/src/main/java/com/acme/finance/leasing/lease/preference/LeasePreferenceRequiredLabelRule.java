package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;

public record LeasePreferenceRequiredLabelRule(String message) implements LeasePreferenceRule {
    @Override
    public List<String> check(LeasePreference item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
