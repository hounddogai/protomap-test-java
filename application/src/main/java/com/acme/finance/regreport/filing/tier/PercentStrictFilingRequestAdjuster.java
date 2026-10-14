package com.acme.finance.regreport.filing.tier;

public record PercentStrictFilingRequestAdjuster(double percent) implements StrictFilingRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictFilingRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
