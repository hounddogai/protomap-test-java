package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBillingWindowAdjuster(double step) implements BillingWindowStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BillingWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
