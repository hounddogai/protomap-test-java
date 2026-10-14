package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduleAllocationRequiredLabelRule(String message) implements ScheduleAllocationRule {
    @Override
    public List<String> check(ScheduleAllocation item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
