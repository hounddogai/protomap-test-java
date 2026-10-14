package com.acme.finance.taxops.withholding.reservation;

import java.util.Map;

public record NameWithholdingReservationAdjuster(
        Map<String, Double> factors) implements WithholdingReservationModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(WithholdingReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
