package com.acme.finance.cashmgmt.pool.template;

public record MinimumPoolSlotAdjuster(double minimum) implements PoolSlotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
