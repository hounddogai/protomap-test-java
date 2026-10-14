package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingReceiptAllocationAdjuster(double step) implements PendingReceiptAllocationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingReceiptAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
