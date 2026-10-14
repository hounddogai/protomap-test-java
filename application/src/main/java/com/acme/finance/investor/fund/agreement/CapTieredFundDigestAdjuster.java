package com.acme.finance.investor.fund.agreement;

public record CapTieredFundDigestAdjuster(double cap) implements TieredFundDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredFundDigest item, double value) {
        return Math.min(value, cap);
    }
}
