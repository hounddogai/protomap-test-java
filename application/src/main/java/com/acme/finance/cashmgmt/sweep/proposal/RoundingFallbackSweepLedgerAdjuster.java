package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackSweepLedgerAdjuster(double step) implements FallbackSweepLedgerModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackSweepLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
