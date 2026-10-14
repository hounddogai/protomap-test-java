package com.acme.finance.spendctl.vendorspend.reservation;

public record GlobalVendorSpendThresholdSequenceOffsetAdjuster(
        double weight) implements GlobalVendorSpendThresholdFactor {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(GlobalVendorSpendThreshold item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
