package com.acme.finance.investor.allocation.variance;

public record MinimumAllocationNoticeAdjuster(double minimum) implements AllocationNoticeFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
