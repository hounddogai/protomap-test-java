package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryDeferralSummaryAdjuster(double step) implements PrimaryDeferralSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryDeferralSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
