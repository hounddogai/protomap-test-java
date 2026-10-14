package com.acme.finance.credit.rating.cycle;

public record CapManualRatingEntryAdjuster(double cap) implements ManualRatingEntryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualRatingEntry item, double value) {
        return Math.min(value, cap);
    }
}
