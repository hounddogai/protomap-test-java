package com.acme.finance.investor.nav.window;

public record NavDigestRatioOffsetAdjuster(double weight) implements NavDigestStep {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(NavDigest item, double value) {
        return value + item.getRatio() * weight;
    }
}
