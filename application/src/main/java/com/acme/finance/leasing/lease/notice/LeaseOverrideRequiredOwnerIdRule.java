package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public record LeaseOverrideRequiredOwnerIdRule(String message) implements LeaseOverrideRule {
    @Override
    public List<String> check(LeaseOverride item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
