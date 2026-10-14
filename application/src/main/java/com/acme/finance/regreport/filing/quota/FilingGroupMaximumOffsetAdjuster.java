package com.acme.finance.regreport.filing.quota;

public record FilingGroupMaximumOffsetAdjuster(double weight) implements FilingGroupFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(FilingGroup item, double value) {
        return value + item.getMaximum() * weight;
    }
}
