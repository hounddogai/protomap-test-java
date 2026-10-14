package com.acme.finance.cashmgmt.cashposition.template;

public record PercentCashPositionEntryAdjuster(double percent) implements CashPositionEntryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CashPositionEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
