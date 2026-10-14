package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public record LeaseOverrideOwnerIdLengthRule(int maxLength) implements LeaseOverrideRule {
    @Override
    public List<String> check(LeaseOverride item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
