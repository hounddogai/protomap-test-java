package com.acme.finance.taxops.taxreturn.group;

public record TaxReturnGroupEndsAtOffsetAdjuster(double weight) implements TaxReturnGroupStep {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(TaxReturnGroup item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
