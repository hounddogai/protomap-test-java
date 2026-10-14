package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public record AllocationPolicyRequiredTimezoneRule(String message) implements AllocationPolicyRule {
    @Override
    public List<String> check(AllocationPolicy item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
