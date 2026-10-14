package com.acme.finance.investor.commitment.baseline;

public record CommitmentPreferenceDurationMinutesOffsetAdjuster(double weight) implements CommitmentPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(CommitmentPreference item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
