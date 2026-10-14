package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationAgreementAdjuster(double step) implements AllocationAgreementFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
