package com.acme.finance.spendctl.purchasecard.policy;

public record ManualPurchaseCardSlotBookingDateOffsetAdjuster(double weight) implements ManualPurchaseCardSlotFactor {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(ManualPurchaseCardSlot item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
