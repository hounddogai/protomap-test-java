package com.acme.finance.revrec.deferral.overrideitem;

public record MinimumManualDeferralClaimAdjuster(double minimum) implements ManualDeferralClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualDeferralClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
