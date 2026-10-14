package com.acme.finance.credit.rating.window;

public record CapPrimaryRatingWindowAdjuster(double cap) implements PrimaryRatingWindowModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryRatingWindow item, double value) {
        return Math.min(value, cap);
    }
}
