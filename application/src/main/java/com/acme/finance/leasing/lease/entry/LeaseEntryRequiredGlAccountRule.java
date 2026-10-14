package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;

public record LeaseEntryRequiredGlAccountRule(String message) implements LeaseEntryRule {
    @Override
    public List<String> check(LeaseEntry item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
