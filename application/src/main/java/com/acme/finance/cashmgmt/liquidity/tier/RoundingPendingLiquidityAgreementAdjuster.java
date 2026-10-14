package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingLiquidityAgreementAdjuster(double step) implements PendingLiquidityAgreementStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingLiquidityAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
