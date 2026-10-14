package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public record PendingLeaseOverrideRequiredTitleRule(String message) implements PendingLeaseOverrideRule {
    @Override
    public List<String> check(PendingLeaseOverride item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
