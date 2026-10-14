package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBillingMappingAdjuster(double step) implements BillingMappingStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BillingMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
