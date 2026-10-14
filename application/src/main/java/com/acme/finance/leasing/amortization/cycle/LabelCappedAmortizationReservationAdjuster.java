package com.acme.finance.leasing.amortization.cycle;

import java.util.Map;

public record LabelCappedAmortizationReservationAdjuster(
        Map<String, Double> factors) implements CappedAmortizationReservationStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CappedAmortizationReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
