package com.acme.finance.credit.exposure.allocation;

public record AdaptiveExposureAllocationMaximumOffsetAdjuster(
        double weight) implements AdaptiveExposureAllocationFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(AdaptiveExposureAllocation item, double value) {
        return value + item.getMaximum() * weight;
    }
}
