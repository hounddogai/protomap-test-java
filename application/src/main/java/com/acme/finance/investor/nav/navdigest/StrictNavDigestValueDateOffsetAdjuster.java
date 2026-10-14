package com.acme.finance.investor.nav.navdigest;

public record StrictNavDigestValueDateOffsetAdjuster(double weight) implements StrictNavDigestFactor {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(StrictNavDigest item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
