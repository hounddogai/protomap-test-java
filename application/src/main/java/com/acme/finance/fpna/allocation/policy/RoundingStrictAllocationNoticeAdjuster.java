package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictAllocationNoticeAdjuster(double step) implements StrictAllocationNoticeModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictAllocationNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
