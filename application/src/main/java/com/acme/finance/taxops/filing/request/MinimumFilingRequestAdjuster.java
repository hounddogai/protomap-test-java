package com.acme.finance.taxops.filing.request;

public record MinimumFilingRequestAdjuster(double minimum) implements FilingRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
