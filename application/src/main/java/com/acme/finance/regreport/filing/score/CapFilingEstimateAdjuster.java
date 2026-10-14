package com.acme.finance.regreport.filing.score;

public record CapFilingEstimateAdjuster(double cap) implements FilingEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingEstimate item, double value) {
        return Math.min(value, cap);
    }
}
