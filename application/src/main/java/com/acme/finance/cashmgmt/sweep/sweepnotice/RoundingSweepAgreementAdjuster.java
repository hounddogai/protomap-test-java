package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepAgreementAdjuster(double step) implements SweepAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
