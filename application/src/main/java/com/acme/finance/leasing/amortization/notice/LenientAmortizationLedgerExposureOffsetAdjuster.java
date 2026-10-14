package com.acme.finance.leasing.amortization.notice;

public record LenientAmortizationLedgerExposureOffsetAdjuster(
        double weight) implements LenientAmortizationLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(LenientAmortizationLedger item, double value) {
        return value + item.getExposure() * weight;
    }
}
