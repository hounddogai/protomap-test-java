package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredExposureAllocationAdjuster(double step) implements TieredExposureAllocationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredExposureAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
