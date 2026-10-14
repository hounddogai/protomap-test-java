package com.acme.finance.leasing.lease.leasepreference;

import java.util.ArrayList;
import java.util.List;

public record LeasePolicyDiscountRangeRule(double min, double max) implements LeasePolicyRule {
    @Override
    public List<String> check(LeasePolicy item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
