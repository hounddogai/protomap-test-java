package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackCapitalCallAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackCapitalCallAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackCapitalCallAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
