package com.acme.finance.fpna.allocation.summary;

public record CapRollingAllocationSummaryAdjuster(double cap) implements RollingAllocationSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingAllocationSummary item, double value) {
        return Math.min(value, cap);
    }
}
