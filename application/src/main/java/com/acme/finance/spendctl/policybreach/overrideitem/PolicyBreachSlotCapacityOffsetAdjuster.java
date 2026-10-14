package com.acme.finance.spendctl.policybreach.overrideitem;

public record PolicyBreachSlotCapacityOffsetAdjuster(double weight) implements PolicyBreachSlotStep {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachSlot item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
