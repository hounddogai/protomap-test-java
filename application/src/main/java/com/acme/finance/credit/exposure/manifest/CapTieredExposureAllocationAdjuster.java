package com.acme.finance.credit.exposure.manifest;

public record CapTieredExposureAllocationAdjuster(double cap) implements TieredExposureAllocationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredExposureAllocation item, double value) {
        return Math.min(value, cap);
    }
}
