package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedLeasePolicyRequiredCodeRule(String message) implements BatchedLeasePolicyRule {
    @Override
    public List<String> check(BatchedLeasePolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
