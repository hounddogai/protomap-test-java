package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineBundleAdjuster(double step) implements CreditLineBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
