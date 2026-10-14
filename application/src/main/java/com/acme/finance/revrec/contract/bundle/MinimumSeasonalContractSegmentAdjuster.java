package com.acme.finance.revrec.contract.bundle;

public record MinimumSeasonalContractSegmentAdjuster(double minimum) implements SeasonalContractSegmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalContractSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
