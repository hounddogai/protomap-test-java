package com.acme.finance.spendctl.vendorspend.variance;

import java.util.Map;

public record LabelVendorSpendReservationAdjuster(
        Map<String, Double> factors) implements VendorSpendReservationModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(VendorSpendReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
