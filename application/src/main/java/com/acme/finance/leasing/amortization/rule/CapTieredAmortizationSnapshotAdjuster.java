package com.acme.finance.leasing.amortization.rule;

public record CapTieredAmortizationSnapshotAdjuster(double cap) implements TieredAmortizationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredAmortizationSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
