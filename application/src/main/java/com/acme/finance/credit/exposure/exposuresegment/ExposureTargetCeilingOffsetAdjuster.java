package com.acme.finance.credit.exposure.exposuresegment;

public record ExposureTargetCeilingOffsetAdjuster(double weight) implements ExposureTargetAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(ExposureTarget item, double value) {
        return value + item.getCeiling() * weight;
    }
}
