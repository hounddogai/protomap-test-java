package com.acme.finance.spendctl.receipt.receiptagreement;

public record CapReceiptMappingAdjuster(double cap) implements ReceiptMappingAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptMapping item, double value) {
        return Math.min(value, cap);
    }
}
