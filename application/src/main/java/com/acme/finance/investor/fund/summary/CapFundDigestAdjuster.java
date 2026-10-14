package com.acme.finance.investor.fund.summary;

public record CapFundDigestAdjuster(double cap) implements FundDigestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundDigest item, double value) {
        return Math.min(value, cap);
    }
}
