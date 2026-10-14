package com.acme.finance.investor.capitalcall.callestimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingCapitalCallEstimateAdjuster(double step) implements PendingCapitalCallEstimateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingCapitalCallEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
