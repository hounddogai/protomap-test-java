package com.acme.finance.regreport.filing.score;

public record PercentFilingEstimateAdjuster(double percent) implements FilingEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
