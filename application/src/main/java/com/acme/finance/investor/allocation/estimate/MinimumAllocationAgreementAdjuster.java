package com.acme.finance.investor.allocation.estimate;

public record MinimumAllocationAgreementAdjuster(double minimum) implements AllocationAgreementFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
