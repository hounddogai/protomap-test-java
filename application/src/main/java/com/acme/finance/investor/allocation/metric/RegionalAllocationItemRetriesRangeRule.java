package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationItemRetriesRangeRule(int min, int max) implements RegionalAllocationItemRule {
    @Override
    public List<String> check(RegionalAllocationItem item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
