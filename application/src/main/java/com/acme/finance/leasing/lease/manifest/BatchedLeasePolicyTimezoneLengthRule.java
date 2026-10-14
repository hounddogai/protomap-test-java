package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedLeasePolicyTimezoneLengthRule(int maxLength) implements BatchedLeasePolicyRule {
    @Override
    public List<String> check(BatchedLeasePolicy item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
