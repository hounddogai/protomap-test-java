package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record FilingPreferenceLimitRangeRule(int min, int max) implements FilingPreferenceRule {
    @Override
    public List<String> check(FilingPreference item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
