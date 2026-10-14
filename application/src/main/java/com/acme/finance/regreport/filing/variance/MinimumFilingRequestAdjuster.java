package com.acme.finance.regreport.filing.variance;

public record MinimumFilingRequestAdjuster(double minimum) implements FilingRequestModifier {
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
