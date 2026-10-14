package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public record RenewalAdjustmentDiscountRangeRule(double min, double max) implements RenewalAdjustmentRule {
    @Override
    public List<String> check(RenewalAdjustment item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
