package com.acme.finance.regreport.validation.manifest;

public record ValidationClaimSequenceOffsetAdjuster(double weight) implements ValidationClaimFactor {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(ValidationClaim item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
