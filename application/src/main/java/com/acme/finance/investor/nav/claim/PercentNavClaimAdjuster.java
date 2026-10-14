package com.acme.finance.investor.nav.claim;

public record PercentNavClaimAdjuster(double percent) implements NavClaimModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
