package com.acme.finance.regreport.filing.estimate;

public record PercentSeasonalFilingEstimateAdjuster(double percent) implements SeasonalFilingEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalFilingEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
