package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationCycleRequiredOwnerIdRule(String message) implements ScheduledAllocationCycleRule {
    @Override
    public List<String> check(ScheduledAllocationCycle item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
