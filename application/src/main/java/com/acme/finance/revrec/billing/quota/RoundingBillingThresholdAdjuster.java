package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBillingThresholdAdjuster(double step) implements BillingThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BillingThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
