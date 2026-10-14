package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedAllocationAgreementAdjuster(double step) implements BatchedAllocationAgreementModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedAllocationAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
