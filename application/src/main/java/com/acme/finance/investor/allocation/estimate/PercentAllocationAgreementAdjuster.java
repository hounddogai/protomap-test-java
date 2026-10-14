package com.acme.finance.investor.allocation.estimate;

public record PercentAllocationAgreementAdjuster(double percent) implements AllocationAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
