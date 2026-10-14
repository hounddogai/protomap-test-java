package com.acme.finance.regreport.validation.rollup;

public record FallbackValidationTargetVersionOffsetAdjuster(double weight) implements FallbackValidationTargetModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(FallbackValidationTarget item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
