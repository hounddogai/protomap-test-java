package com.acme.finance.cashmgmt.pool.template;

public record PercentPoolSlotAdjuster(double percent) implements PoolSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
