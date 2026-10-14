package com.acme.finance.credit.creditline.checkpoint;

public record PercentCreditLineAllocationAdjuster(double percent) implements CreditLineAllocationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
