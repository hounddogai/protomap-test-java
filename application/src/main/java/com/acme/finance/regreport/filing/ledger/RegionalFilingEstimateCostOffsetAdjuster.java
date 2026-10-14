package com.acme.finance.regreport.filing.ledger;

public record RegionalFilingEstimateCostOffsetAdjuster(double weight) implements RegionalFilingEstimateModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(RegionalFilingEstimate item, double value) {
        return value + item.getCost() * weight;
    }
}
