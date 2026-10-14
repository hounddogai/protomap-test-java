package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAmortizationSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements AmortizationSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AmortizationSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
