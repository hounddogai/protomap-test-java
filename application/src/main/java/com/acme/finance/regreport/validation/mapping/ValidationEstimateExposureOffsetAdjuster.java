package com.acme.finance.regreport.validation.mapping;

public record ValidationEstimateExposureOffsetAdjuster(double weight) implements ValidationEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(ValidationEstimate item, double value) {
        return value + item.getExposure() * weight;
    }
}
