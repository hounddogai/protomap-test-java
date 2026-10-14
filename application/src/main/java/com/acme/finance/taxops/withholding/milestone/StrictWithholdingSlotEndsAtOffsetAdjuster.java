package com.acme.finance.taxops.withholding.milestone;

public record StrictWithholdingSlotEndsAtOffsetAdjuster(double weight) implements StrictWithholdingSlotFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(StrictWithholdingSlot item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
