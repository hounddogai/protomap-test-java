package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineEstimateAdjuster(double step) implements CreditLineEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
