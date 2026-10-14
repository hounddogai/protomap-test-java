package com.acme.finance.spendctl.vendorspend.variance;

public record PercentVendorSpendReservationAdjuster(double percent) implements VendorSpendReservationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
