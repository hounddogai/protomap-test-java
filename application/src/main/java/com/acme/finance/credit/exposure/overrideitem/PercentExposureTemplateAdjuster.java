package com.acme.finance.credit.exposure.overrideitem;

public record PercentExposureTemplateAdjuster(double percent) implements ExposureTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
