package com.acme.finance.investor.allocation.allocationassignment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackAllocationAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackAllocationAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackAllocationAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
