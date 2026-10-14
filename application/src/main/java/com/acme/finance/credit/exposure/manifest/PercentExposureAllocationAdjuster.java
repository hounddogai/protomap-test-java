package com.acme.finance.credit.exposure.manifest;

public record PercentExposureAllocationAdjuster(double percent) implements ExposureAllocationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
