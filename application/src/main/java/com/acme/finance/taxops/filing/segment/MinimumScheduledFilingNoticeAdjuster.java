package com.acme.finance.taxops.filing.segment;

public record MinimumScheduledFilingNoticeAdjuster(double minimum) implements ScheduledFilingNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledFilingNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
