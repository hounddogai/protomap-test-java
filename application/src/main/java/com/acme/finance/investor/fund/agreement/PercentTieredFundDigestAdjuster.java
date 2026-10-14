package com.acme.finance.investor.fund.agreement;

public record PercentTieredFundDigestAdjuster(double percent) implements TieredFundDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredFundDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
