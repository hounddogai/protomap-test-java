package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureAllocationAdjuster(double step) implements ExposureAllocationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
