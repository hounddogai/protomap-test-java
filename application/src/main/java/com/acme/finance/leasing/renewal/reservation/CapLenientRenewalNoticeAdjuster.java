package com.acme.finance.leasing.renewal.reservation;

public record CapLenientRenewalNoticeAdjuster(double cap) implements LenientRenewalNoticeModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientRenewalNotice item, double value) {
        return Math.min(value, cap);
    }
}
