package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultReceiptCycleAdjuster(double step) implements DefaultReceiptCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultReceiptCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
