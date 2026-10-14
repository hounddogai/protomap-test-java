package com.acme.finance.leasing.amortization.overrideitem;

public record PercentPendingAmortizationDigestAdjuster(double percent) implements PendingAmortizationDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingAmortizationDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
