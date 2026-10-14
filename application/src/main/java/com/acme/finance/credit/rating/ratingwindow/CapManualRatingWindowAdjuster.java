package com.acme.finance.credit.rating.ratingwindow;

public record CapManualRatingWindowAdjuster(double cap) implements ManualRatingWindowFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualRatingWindow item, double value) {
        return Math.min(value, cap);
    }
}
