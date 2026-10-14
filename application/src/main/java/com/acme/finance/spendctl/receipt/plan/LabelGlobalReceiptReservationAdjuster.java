package com.acme.finance.spendctl.receipt.plan;

import java.util.Map;

public record LabelGlobalReceiptReservationAdjuster(
        Map<String, Double> factors) implements GlobalReceiptReservationAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(GlobalReceiptReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
