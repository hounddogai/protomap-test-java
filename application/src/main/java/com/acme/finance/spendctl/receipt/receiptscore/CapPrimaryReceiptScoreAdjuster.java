package com.acme.finance.spendctl.receipt.receiptscore;

public record CapPrimaryReceiptScoreAdjuster(double cap) implements PrimaryReceiptScoreModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryReceiptScore item, double value) {
        return Math.min(value, cap);
    }
}
