package com.acme.finance.revrec.deferral.overrideitem;

public record CapCappedDeferralRecordAdjuster(double cap) implements CappedDeferralRecordModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedDeferralRecord item, double value) {
        return Math.min(value, cap);
    }
}
