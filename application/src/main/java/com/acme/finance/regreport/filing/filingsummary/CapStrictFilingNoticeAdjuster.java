package com.acme.finance.regreport.filing.filingsummary;

public record CapStrictFilingNoticeAdjuster(double cap) implements StrictFilingNoticeStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictFilingNotice item, double value) {
        return Math.min(value, cap);
    }
}
