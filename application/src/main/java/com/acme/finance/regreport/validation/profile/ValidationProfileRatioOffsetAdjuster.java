package com.acme.finance.regreport.validation.profile;

public record ValidationProfileRatioOffsetAdjuster(double weight) implements ValidationProfileModifier {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(ValidationProfile item, double value) {
        return value + item.getRatio() * weight;
    }
}
