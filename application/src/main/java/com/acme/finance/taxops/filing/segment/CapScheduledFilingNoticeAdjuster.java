package com.acme.finance.taxops.filing.segment;

public record CapScheduledFilingNoticeAdjuster(double cap) implements ScheduledFilingNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledFilingNotice item, double value) {
        return Math.min(value, cap);
    }
}
