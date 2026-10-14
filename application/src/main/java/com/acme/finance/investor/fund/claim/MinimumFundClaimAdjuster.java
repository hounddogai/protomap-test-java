package com.acme.finance.investor.fund.claim;

public record MinimumFundClaimAdjuster(double minimum) implements FundClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
