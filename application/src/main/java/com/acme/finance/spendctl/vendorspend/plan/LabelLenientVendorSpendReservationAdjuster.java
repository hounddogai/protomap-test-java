package com.acme.finance.spendctl.vendorspend.plan;

import java.util.Map;

public record LabelLenientVendorSpendReservationAdjuster(
        Map<String, Double> factors) implements LenientVendorSpendReservationStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LenientVendorSpendReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
