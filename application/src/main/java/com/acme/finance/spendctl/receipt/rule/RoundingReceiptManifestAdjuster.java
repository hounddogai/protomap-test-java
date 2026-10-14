package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptManifestAdjuster(double step) implements ReceiptManifestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
