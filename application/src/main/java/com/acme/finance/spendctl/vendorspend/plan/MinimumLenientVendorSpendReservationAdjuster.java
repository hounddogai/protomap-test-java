package com.acme.finance.spendctl.vendorspend.plan;

public record MinimumLenientVendorSpendReservationAdjuster(
        double minimum) implements LenientVendorSpendReservationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientVendorSpendReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
