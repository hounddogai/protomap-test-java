package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPerformanceObligationSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements PerformanceObligationSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PerformanceObligationSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
