package com.acme.finance.leasing.lease.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingLeasePolicyNameLengthRule(int maxLength) implements PendingLeasePolicyRule {
    @Override
    public List<String> check(PendingLeasePolicy item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
