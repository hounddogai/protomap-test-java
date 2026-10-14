package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientAmortizationLedgerAdjuster(double step) implements LenientAmortizationLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientAmortizationLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
