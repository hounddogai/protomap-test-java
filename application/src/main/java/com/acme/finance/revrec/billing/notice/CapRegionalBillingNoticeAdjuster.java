package com.acme.finance.revrec.billing.notice;

public record CapRegionalBillingNoticeAdjuster(double cap) implements RegionalBillingNoticeModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalBillingNotice item, double value) {
        return Math.min(value, cap);
    }
}
