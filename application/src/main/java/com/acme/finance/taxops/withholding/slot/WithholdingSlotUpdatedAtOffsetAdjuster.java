package com.acme.finance.taxops.withholding.slot;

public record WithholdingSlotUpdatedAtOffsetAdjuster(double weight) implements WithholdingSlotStep {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(WithholdingSlot item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
