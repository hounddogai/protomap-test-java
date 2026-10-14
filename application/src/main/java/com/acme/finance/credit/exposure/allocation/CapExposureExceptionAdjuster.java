package com.acme.finance.credit.exposure.allocation;

public record CapExposureExceptionAdjuster(double cap) implements ExposureExceptionFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureException item, double value) {
        return Math.min(value, cap);
    }
}
