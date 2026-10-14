package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.List;

public record AccrualReservationTaxRateRangeRule(double min, double max) implements AccrualReservationRule {
    @Override
    public List<String> check(AccrualReservation item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
