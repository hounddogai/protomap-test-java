package com.acme.finance.regreport.filing.variance;

public record PercentFilingRequestAdjuster(double percent) implements FilingRequestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
