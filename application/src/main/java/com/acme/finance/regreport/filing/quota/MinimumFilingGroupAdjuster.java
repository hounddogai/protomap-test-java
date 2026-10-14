package com.acme.finance.regreport.filing.quota;

public record MinimumFilingGroupAdjuster(double minimum) implements FilingGroupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
