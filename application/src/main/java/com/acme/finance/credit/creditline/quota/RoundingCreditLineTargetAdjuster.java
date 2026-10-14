package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineTargetAdjuster(double step) implements CreditLineTargetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
