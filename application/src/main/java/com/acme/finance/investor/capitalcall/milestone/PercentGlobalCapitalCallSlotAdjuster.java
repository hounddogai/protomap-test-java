package com.acme.finance.investor.capitalcall.milestone;

public record PercentGlobalCapitalCallSlotAdjuster(double percent) implements GlobalCapitalCallSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalCapitalCallSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
