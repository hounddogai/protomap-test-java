package com.acme.finance.leasing.amortization.notice;

public record CapLenientAmortizationLedgerAdjuster(double cap) implements LenientAmortizationLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientAmortizationLedger item, double value) {
        return Math.min(value, cap);
    }
}
