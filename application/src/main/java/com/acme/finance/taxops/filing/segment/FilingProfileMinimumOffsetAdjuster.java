package com.acme.finance.taxops.filing.segment;

public record FilingProfileMinimumOffsetAdjuster(double weight) implements FilingProfileStep {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(FilingProfile item, double value) {
        return value + item.getMinimum() * weight;
    }
}
