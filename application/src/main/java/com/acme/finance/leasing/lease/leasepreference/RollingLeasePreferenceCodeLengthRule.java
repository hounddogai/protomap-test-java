package com.acme.finance.leasing.lease.leasepreference;

import java.util.ArrayList;
import java.util.List;

public record RollingLeasePreferenceCodeLengthRule(int maxLength) implements RollingLeasePreferenceRule {
    @Override
    public List<String> check(RollingLeasePreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
