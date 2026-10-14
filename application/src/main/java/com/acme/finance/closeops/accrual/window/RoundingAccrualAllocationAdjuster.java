package com.acme.finance.closeops.accrual.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualAllocationAdjuster(double step) implements AccrualAllocationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
