package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalBillingSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalBillingSegmentStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalBillingSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
