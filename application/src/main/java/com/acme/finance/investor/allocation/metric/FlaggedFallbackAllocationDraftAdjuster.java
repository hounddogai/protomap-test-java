package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackAllocationDraftAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackAllocationDraftStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackAllocationDraft item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
