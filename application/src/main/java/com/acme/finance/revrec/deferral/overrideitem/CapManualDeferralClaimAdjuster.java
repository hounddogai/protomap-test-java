package com.acme.finance.revrec.deferral.overrideitem;

public record CapManualDeferralClaimAdjuster(double cap) implements ManualDeferralClaimModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualDeferralClaim item, double value) {
        return Math.min(value, cap);
    }
}
