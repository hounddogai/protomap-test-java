package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVendorSpendReservationAdjuster(double step) implements VendorSpendReservationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VendorSpendReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
