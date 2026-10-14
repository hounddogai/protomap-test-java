package com.acme.finance.regreport.filing.estimate;

public record MinimumSeasonalFilingEstimateAdjuster(double minimum) implements SeasonalFilingEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalFilingEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
