package com.acme.finance.spendctl.receipt.cycle;

public record CapDefaultReceiptCycleAdjuster(double cap) implements DefaultReceiptCycleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultReceiptCycle item, double value) {
        return Math.min(value, cap);
    }
}
