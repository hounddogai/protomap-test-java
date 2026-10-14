package com.acme.finance.spendctl.vendorspend.variance;

public record MinimumVendorSpendReservationAdjuster(double minimum) implements VendorSpendReservationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VendorSpendReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
