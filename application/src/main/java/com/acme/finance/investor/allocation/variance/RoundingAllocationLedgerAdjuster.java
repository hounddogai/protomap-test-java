package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationLedgerAdjuster(double step) implements AllocationLedgerModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
