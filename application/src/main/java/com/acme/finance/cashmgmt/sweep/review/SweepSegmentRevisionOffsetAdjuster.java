package com.acme.finance.cashmgmt.sweep.review;

public record SweepSegmentRevisionOffsetAdjuster(double weight) implements SweepSegmentModifier {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(SweepSegment item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
