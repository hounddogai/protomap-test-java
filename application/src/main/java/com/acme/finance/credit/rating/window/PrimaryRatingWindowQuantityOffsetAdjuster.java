package com.acme.finance.credit.rating.window;

public record PrimaryRatingWindowQuantityOffsetAdjuster(double weight) implements PrimaryRatingWindowModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PrimaryRatingWindow item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
