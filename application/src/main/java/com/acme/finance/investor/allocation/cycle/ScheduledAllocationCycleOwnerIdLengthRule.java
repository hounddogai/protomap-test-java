package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationCycleOwnerIdLengthRule(int maxLength) implements ScheduledAllocationCycleRule {
    @Override
    public List<String> check(ScheduledAllocationCycle item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
