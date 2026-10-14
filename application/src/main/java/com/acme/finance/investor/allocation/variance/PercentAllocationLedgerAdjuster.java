package com.acme.finance.investor.allocation.variance;

public record PercentAllocationLedgerAdjuster(double percent) implements AllocationLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
