package com.acme.finance.credit.exposure.segment;

public record PercentExposureSlotAdjuster(double percent) implements ExposureSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
