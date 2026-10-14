package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBillingProfileAdjuster(double step) implements BillingProfileModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BillingProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
