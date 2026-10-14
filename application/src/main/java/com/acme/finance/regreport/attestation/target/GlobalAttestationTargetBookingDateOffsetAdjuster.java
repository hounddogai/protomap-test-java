package com.acme.finance.regreport.attestation.target;

public record GlobalAttestationTargetBookingDateOffsetAdjuster(
        double weight) implements GlobalAttestationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(GlobalAttestationTarget item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
