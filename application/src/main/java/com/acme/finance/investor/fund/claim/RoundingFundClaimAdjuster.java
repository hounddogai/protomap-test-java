package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundClaimAdjuster(double step) implements FundClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
