package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictAmortizationRecordAdjuster(double step) implements StrictAmortizationRecordFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictAmortizationRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
