package com.acme.finance.spendctl.receipt.score;

public record PercentReceiptGroupAdjuster(double percent) implements ReceiptGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
