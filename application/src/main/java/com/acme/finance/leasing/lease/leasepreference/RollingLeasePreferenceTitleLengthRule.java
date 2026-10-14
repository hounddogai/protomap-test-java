package com.acme.finance.leasing.lease.leasepreference;

import java.util.ArrayList;
import java.util.List;

public record RollingLeasePreferenceTitleLengthRule(int maxLength) implements RollingLeasePreferenceRule {
    @Override
    public List<String> check(RollingLeasePreference item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
