package com.acme.finance.regreport.filing.ledger;

public record MinimumRegionalFilingEstimateAdjuster(double minimum) implements RegionalFilingEstimateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalFilingEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
