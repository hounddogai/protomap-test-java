package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationItemRequiredTimezoneRule(String message) implements FallbackAllocationItemRule {
    @Override
    public List<String> check(FallbackAllocationItem item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
