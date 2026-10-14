package com.acme.finance.credit.exposure.manifest;

public record MinimumTieredExposureAllocationAdjuster(double minimum) implements TieredExposureAllocationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredExposureAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
