package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationClaimSourceLengthRule(int maxLength) implements ScheduledAllocationClaimRule {
    @Override
    public List<String> check(ScheduledAllocationClaim item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
