package com.acme.finance.revrec.performanceobligation.obligationledger;

public record GlobalPerformanceObligationLedgerMarginOffsetAdjuster(
        double weight) implements GlobalPerformanceObligationLedgerModifier {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(GlobalPerformanceObligationLedger item, double value) {
        return value + item.getMargin() * weight;
    }
}
