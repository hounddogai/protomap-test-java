package com.acme.finance.fpna.variance.draft;

public record VarianceNoticeExposureOffsetAdjuster(double weight) implements VarianceNoticeStep {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(VarianceNotice item, double value) {
        return value + item.getExposure() * weight;
    }
}
