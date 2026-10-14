package com.acme.finance.fpna.driver.rule;

public record CapStrictDriverLedgerAdjuster(double cap) implements StrictDriverLedgerStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictDriverLedger item, double value) {
        return Math.min(value, cap);
    }
}
