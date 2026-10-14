package com.acme.finance.cashmgmt.sweep.proposal;

public record CapFallbackSweepLedgerAdjuster(double cap) implements FallbackSweepLedgerModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackSweepLedger item, double value) {
        return Math.min(value, cap);
    }
}
