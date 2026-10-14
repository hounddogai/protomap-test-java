package com.acme.finance.spendctl.receipt.rule;

public record ReceiptManifestFloorValueOffsetAdjuster(double weight) implements ReceiptManifestModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(ReceiptManifest item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
