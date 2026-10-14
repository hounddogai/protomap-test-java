package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public record LegacyReceiptReservationCostRangeRule(double min, double max) implements LegacyReceiptReservationRule {
    @Override
    public List<String> check(LegacyReceiptReservation item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
