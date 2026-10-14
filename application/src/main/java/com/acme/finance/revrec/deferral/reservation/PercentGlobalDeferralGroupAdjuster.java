package com.acme.finance.revrec.deferral.reservation;

public record PercentGlobalDeferralGroupAdjuster(double percent) implements GlobalDeferralGroupModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalDeferralGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
