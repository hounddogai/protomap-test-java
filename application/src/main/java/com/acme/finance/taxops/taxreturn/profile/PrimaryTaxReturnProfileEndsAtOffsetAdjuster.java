package com.acme.finance.taxops.taxreturn.profile;

public record PrimaryTaxReturnProfileEndsAtOffsetAdjuster(double weight) implements PrimaryTaxReturnProfileFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(PrimaryTaxReturnProfile item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
