package com.acme.finance.investor.fund.claim;

public record CapFundClaimAdjuster(double cap) implements FundClaimAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundClaim item, double value) {
        return Math.min(value, cap);
    }
}
