package com.acme.finance.spendctl.vendorspend.variance;

public record CapVendorSpendReservationAdjuster(double cap) implements VendorSpendReservationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VendorSpendReservation item, double value) {
        return Math.min(value, cap);
    }
}
