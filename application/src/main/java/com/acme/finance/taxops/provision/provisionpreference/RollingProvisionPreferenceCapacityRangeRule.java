package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;

public record RollingProvisionPreferenceCapacityRangeRule(int min, int max) implements RollingProvisionPreferenceRule {
    @Override
    public List<String> check(RollingProvisionPreference item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
