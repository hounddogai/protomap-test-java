package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public record LegacyRenewalCycleVersionRangeRule(int min, int max) implements LegacyRenewalCycleRule {
    @Override
    public List<String> check(LegacyRenewalCycle item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
