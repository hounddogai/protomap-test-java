package com.acme.finance.spendctl.vendorspend.plan;

public record PercentLenientVendorSpendReservationAdjuster(
        double percent) implements LenientVendorSpendReservationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientVendorSpendReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
