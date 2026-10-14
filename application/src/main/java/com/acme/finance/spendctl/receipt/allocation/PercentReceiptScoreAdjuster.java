package com.acme.finance.spendctl.receipt.allocation;

public record PercentReceiptScoreAdjuster(double percent) implements ReceiptScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
