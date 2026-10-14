package com.acme.finance.investor.allocation.allocationwindow;

public record PercentBatchedAllocationAgreementAdjuster(double percent) implements BatchedAllocationAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedAllocationAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
