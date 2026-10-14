package com.acme.finance.spendctl.receipt.receiptagreement;

public record PercentReceiptMappingAdjuster(double percent) implements ReceiptMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
