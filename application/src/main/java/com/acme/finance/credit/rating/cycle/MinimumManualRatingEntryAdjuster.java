package com.acme.finance.credit.rating.cycle;

public record MinimumManualRatingEntryAdjuster(double minimum) implements ManualRatingEntryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualRatingEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
