package com.acme.finance.credit.limitbreach.snapshot;

public record PercentLimitBreachSlotAdjuster(double percent) implements LimitBreachSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LimitBreachSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
