package com.acme.finance.regreport.filing.estimate;

public record CapSeasonalFilingEstimateAdjuster(double cap) implements SeasonalFilingEstimateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalFilingEstimate item, double value) {
        return Math.min(value, cap);
    }
}
