package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientSweepAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientSweepAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientSweepAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
