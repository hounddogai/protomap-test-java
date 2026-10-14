package com.acme.finance.leasing.rightofuse.request;

public record MinimumPendingRightOfUseRequestAdjuster(double minimum) implements PendingRightOfUseRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingRightOfUseRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
