package com.acme.finance.credit.exposure.group;

public record CapExposureGroupAdjuster(double cap) implements ExposureGroupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureGroup item, double value) {
        return Math.min(value, cap);
    }
}
