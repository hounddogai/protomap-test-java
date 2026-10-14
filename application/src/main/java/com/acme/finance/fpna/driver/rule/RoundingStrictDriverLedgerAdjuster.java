package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictDriverLedgerAdjuster(double step) implements StrictDriverLedgerStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictDriverLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
