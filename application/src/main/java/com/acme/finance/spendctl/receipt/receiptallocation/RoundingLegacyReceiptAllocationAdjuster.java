package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyReceiptAllocationAdjuster(double step) implements LegacyReceiptAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyReceiptAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
