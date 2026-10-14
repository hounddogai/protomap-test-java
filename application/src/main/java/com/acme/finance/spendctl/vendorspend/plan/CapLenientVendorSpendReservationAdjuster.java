package com.acme.finance.spendctl.vendorspend.plan;

public record CapLenientVendorSpendReservationAdjuster(double cap) implements LenientVendorSpendReservationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientVendorSpendReservation item, double value) {
        return Math.min(value, cap);
    }
}
