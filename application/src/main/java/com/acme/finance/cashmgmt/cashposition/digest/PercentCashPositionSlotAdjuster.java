package com.acme.finance.cashmgmt.cashposition.digest;

public record PercentCashPositionSlotAdjuster(double percent) implements CashPositionSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CashPositionSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
