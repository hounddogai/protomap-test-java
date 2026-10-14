package com.acme.finance.regreport.filing.ledger;

public record PercentRegionalFilingEstimateAdjuster(double percent) implements RegionalFilingEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalFilingEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
