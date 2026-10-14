package com.acme.finance.credit.exposure.overrideitem;

public record CapExposureTemplateAdjuster(double cap) implements ExposureTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureTemplate item, double value) {
        return Math.min(value, cap);
    }
}
