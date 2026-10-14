package com.acme.finance.credit.rating.agreement;

public record CapPendingRatingRequestAdjuster(double cap) implements PendingRatingRequestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingRatingRequest item, double value) {
        return Math.min(value, cap);
    }
}
