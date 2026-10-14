package com.acme.finance.spendctl.receipt.receiptscore;

public record PrimaryReceiptScoreSequenceOffsetAdjuster(double weight) implements PrimaryReceiptScoreModifier {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(PrimaryReceiptScore item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
