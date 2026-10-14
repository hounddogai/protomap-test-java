package com.acme.finance.fpna.allocation.policy;

public record MinimumStrictAllocationNoticeAdjuster(double minimum) implements StrictAllocationNoticeModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictAllocationNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
