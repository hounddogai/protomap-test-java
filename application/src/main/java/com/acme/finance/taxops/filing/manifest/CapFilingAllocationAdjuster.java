package com.acme.finance.taxops.filing.manifest;

public record CapFilingAllocationAdjuster(double cap) implements FilingAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingAllocation item, double value) {
        return Math.min(value, cap);
    }
}
