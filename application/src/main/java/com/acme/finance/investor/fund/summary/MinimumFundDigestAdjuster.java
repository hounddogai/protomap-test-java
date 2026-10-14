package com.acme.finance.investor.fund.summary;

public record MinimumFundDigestAdjuster(double minimum) implements FundDigestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
