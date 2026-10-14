package com.acme.finance.taxops.withholding.estimate;

public record CapScheduledWithholdingNoticeAdjuster(double cap) implements ScheduledWithholdingNoticeStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledWithholdingNotice item, double value) {
        return Math.min(value, cap);
    }
}
