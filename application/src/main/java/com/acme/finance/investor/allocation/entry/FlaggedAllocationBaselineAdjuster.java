package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAllocationBaselineAdjuster(
        Registry flags,
        String flag,
        double percent) implements AllocationBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AllocationBaseline item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
