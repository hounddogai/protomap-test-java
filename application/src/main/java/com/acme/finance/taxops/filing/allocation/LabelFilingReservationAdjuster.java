package com.acme.finance.taxops.filing.allocation;

import java.util.Map;

public record LabelFilingReservationAdjuster(Map<String, Double> factors) implements FilingReservationAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FilingReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
