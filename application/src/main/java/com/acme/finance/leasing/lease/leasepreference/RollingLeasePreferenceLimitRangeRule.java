package com.acme.finance.leasing.lease.leasepreference;

import java.util.ArrayList;
import java.util.List;

public record RollingLeasePreferenceLimitRangeRule(int min, int max) implements RollingLeasePreferenceRule {
    @Override
    public List<String> check(RollingLeasePreference item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
