package com.acme.finance.revrec.deferral.reservation;

public record CapGlobalDeferralGroupAdjuster(double cap) implements GlobalDeferralGroupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalDeferralGroup item, double value) {
        return Math.min(value, cap);
    }
}
