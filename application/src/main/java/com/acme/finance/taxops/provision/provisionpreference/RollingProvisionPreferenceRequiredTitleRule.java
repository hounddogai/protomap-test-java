package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;

public record RollingProvisionPreferenceRequiredTitleRule(String message) implements RollingProvisionPreferenceRule {
    @Override
    public List<String> check(RollingProvisionPreference item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
