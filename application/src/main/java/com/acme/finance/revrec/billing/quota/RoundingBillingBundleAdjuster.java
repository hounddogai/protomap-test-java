package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBillingBundleAdjuster(double step) implements BillingBundleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BillingBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
