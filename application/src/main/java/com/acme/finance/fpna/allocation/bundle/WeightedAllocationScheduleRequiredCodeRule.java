package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record WeightedAllocationScheduleRequiredCodeRule(String message) implements WeightedAllocationScheduleRule {
    @Override
    public List<String> check(WeightedAllocationSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
