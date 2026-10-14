package com.acme.finance.closeops.accrual.quota;

public record PercentAccrualSlotAdjuster(double percent) implements AccrualSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
