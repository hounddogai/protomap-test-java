package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalRenewalReservationRateRangeRule(double min, double max) implements GlobalRenewalReservationRule {
    @Override
    public List<String> check(GlobalRenewalReservation item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
