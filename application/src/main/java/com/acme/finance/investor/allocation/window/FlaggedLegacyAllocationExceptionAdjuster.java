package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyAllocationExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyAllocationExceptionStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyAllocationException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
