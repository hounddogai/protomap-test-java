package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedBillingSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedBillingSegmentStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedBillingSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
