package com.acme.finance.credit.limitbreach.digest;

public record LegacyLimitBreachSlotCreatedAtOffsetAdjuster(double weight) implements LegacyLimitBreachSlotAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(LegacyLimitBreachSlot item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
