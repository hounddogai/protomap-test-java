package com.acme.finance.regreport.validation.mapping;

public record ValidationMappingFloorValueOffsetAdjuster(double weight) implements ValidationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(ValidationMapping item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
