package com.acme.finance.cashmgmt.sweep.target;

public record MinimumPendingSweepNoticeAdjuster(double minimum) implements PendingSweepNoticeModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingSweepNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
