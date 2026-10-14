package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualScoreAdjuster(double step) implements AccrualScoreFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
