package com.acme.finance.credit.rating.window;

public record PercentPrimaryRatingWindowAdjuster(double percent) implements PrimaryRatingWindowModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryRatingWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
