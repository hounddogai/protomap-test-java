package com.acme.finance.leasing.lease.leasepreference;

import java.util.ArrayList;
import java.util.List;

public record LeasePolicyRequiredNameRule(String message) implements LeasePolicyRule {
    @Override
    public List<String> check(LeasePolicy item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
