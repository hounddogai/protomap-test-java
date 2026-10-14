package com.acme.finance.investor.nav.navdigest;

public record PercentStrictNavDigestAdjuster(double percent) implements StrictNavDigestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictNavDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
