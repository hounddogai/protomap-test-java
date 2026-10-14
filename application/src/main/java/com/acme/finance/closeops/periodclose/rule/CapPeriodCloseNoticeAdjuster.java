package com.acme.finance.closeops.periodclose.rule;

public record CapPeriodCloseNoticeAdjuster(double cap) implements PeriodCloseNoticeModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseNotice item, double value) {
        return Math.min(value, cap);
    }
}
