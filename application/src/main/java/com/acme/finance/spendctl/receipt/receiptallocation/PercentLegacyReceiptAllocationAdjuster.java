package com.acme.finance.spendctl.receipt.receiptallocation;

public record PercentLegacyReceiptAllocationAdjuster(double percent) implements LegacyReceiptAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyReceiptAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
