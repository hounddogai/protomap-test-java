package com.acme.finance.spendctl.vendorspend.plan;

import java.util.List;

public record TieredLenientVendorSpendReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientVendorSpendReservationStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientVendorSpendReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
