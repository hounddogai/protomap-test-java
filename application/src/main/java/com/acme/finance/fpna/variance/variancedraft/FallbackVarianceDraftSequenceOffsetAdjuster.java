package com.acme.finance.fpna.variance.variancedraft;

public record FallbackVarianceDraftSequenceOffsetAdjuster(double weight) implements FallbackVarianceDraftAdjuster {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(FallbackVarianceDraft item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
