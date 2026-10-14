package com.acme.finance.leasing.amortization.notice;

public record PercentLenientAmortizationLedgerAdjuster(double percent) implements LenientAmortizationLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientAmortizationLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
