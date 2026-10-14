package com.acme.finance.regreport.validation.target;

public record ValidationTargetMinimumOffsetAdjuster(double weight) implements ValidationTargetModifier {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(ValidationTarget item, double value) {
        return value + item.getMinimum() * weight;
    }
}
