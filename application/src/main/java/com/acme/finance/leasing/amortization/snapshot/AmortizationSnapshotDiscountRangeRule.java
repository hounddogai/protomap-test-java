package com.acme.finance.leasing.amortization.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AmortizationSnapshotDiscountRangeRule(double min, double max) implements AmortizationSnapshotRule {
    @Override
    public List<String> check(AmortizationSnapshot item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
