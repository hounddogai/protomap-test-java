package com.acme.finance.spendctl.receipt.quota;

import java.util.Map;

public record TitleRollingReceiptReservationAdjuster(
        Map<String, Double> factors) implements RollingReceiptReservationStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RollingReceiptReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
