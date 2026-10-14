package com.acme.finance.taxops.filing.allocation;

public record CapCappedFilingAllocationAdjuster(double cap) implements CappedFilingAllocationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedFilingAllocation item, double value) {
        return Math.min(value, cap);
    }
}
