package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineAllocationAdjuster(double step) implements CreditLineAllocationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
