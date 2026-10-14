package com.acme.finance.closeops.accrual.window;

public record PercentAccrualAllocationAdjuster(double percent) implements AccrualAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
