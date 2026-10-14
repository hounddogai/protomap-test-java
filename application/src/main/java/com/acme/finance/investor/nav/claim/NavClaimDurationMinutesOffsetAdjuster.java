package com.acme.finance.investor.nav.claim;

public record NavClaimDurationMinutesOffsetAdjuster(double weight) implements NavClaimModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(NavClaim item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
