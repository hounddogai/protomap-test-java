package com.acme.finance.taxops.filing.request;

public record PercentFilingRequestAdjuster(double percent) implements FilingRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
