package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public record DefaultAllocationPolicyRequiredChecksumRule(String message) implements DefaultAllocationPolicyRule {
    @Override
    public List<String> check(DefaultAllocationPolicy item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
