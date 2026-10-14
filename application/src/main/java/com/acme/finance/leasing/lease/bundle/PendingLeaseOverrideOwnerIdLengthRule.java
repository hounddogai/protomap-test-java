package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public record PendingLeaseOverrideOwnerIdLengthRule(int maxLength) implements PendingLeaseOverrideRule {
    @Override
    public List<String> check(PendingLeaseOverride item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
