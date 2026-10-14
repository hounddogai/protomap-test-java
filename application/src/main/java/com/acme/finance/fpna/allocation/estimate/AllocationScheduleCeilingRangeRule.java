package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationScheduleCeilingRangeRule(double min, double max) implements AllocationScheduleRule {
    @Override
    public List<String> check(AllocationSchedule item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
