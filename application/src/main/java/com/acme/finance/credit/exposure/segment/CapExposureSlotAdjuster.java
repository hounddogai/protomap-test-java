package com.acme.finance.credit.exposure.segment;

public record CapExposureSlotAdjuster(double cap) implements ExposureSlotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureSlot item, double value) {
        return Math.min(value, cap);
    }
}
