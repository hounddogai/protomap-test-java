package com.acme.finance.revrec.schedule.metric;

public record CappedScheduleBundleRevisionOffsetAdjuster(double weight) implements CappedScheduleBundleFactor {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(CappedScheduleBundle item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
