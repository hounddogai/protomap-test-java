package com.acme.finance.credit.rating.request;

public record CapFallbackRatingBaselineAdjuster(double cap) implements FallbackRatingBaselineFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackRatingBaseline item, double value) {
        return Math.min(value, cap);
    }
}
