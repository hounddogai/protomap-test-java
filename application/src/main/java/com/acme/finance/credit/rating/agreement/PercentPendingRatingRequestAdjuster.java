package com.acme.finance.credit.rating.agreement;

public record PercentPendingRatingRequestAdjuster(double percent) implements PendingRatingRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingRatingRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
