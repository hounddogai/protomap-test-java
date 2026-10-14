package com.acme.finance.fpna.variance.cycle;

public record RegionalVarianceAllocationRevisionOffsetAdjuster(
        double weight) implements RegionalVarianceAllocationModifier {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(RegionalVarianceAllocation item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
