package com.acme.finance.spendctl.vendorspend.plan;

public record LenientVendorSpendReservationRevisionOffsetAdjuster(
        double weight) implements LenientVendorSpendReservationStep {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(LenientVendorSpendReservation item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
