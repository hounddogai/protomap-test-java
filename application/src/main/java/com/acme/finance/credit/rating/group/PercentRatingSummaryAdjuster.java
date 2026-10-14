package com.acme.finance.credit.rating.group;

public record PercentRatingSummaryAdjuster(double percent) implements RatingSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
