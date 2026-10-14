package com.acme.finance.fpna.allocation.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationLedgerAdjuster(double step) implements AllocationLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
