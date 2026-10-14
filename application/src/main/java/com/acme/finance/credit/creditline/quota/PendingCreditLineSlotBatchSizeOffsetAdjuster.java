package com.acme.finance.credit.creditline.quota;

public record PendingCreditLineSlotBatchSizeOffsetAdjuster(double weight) implements PendingCreditLineSlotAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(PendingCreditLineSlot item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
