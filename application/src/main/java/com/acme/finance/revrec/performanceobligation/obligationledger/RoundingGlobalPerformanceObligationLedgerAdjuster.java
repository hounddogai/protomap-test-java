package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalPerformanceObligationLedgerAdjuster(
        double step) implements GlobalPerformanceObligationLedgerModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalPerformanceObligationLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
