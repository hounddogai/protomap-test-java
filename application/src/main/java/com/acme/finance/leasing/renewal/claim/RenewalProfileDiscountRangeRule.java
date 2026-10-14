package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public record RenewalProfileDiscountRangeRule(double min, double max) implements RenewalProfileRule {
    @Override
    public List<String> check(RenewalProfile item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
