package com.acme.finance.regreport.filing.estimate;

public record SeasonalFilingEstimateCapacityOffsetAdjuster(double weight) implements SeasonalFilingEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(SeasonalFilingEstimate item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
