package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBillingEstimateAdjuster(double step) implements BillingEstimateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BillingEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
