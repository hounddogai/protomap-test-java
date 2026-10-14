package com.acme.finance.investor.capitalcall.manifest;

public record CapCapitalCallNoticeAdjuster(double cap) implements CapitalCallNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallNotice item, double value) {
        return Math.min(value, cap);
    }
}
