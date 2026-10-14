package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationAuditAdjuster(double step) implements AllocationAuditStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
