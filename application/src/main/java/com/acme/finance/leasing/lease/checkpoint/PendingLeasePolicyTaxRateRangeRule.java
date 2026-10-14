package com.acme.finance.leasing.lease.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingLeasePolicyTaxRateRangeRule(double min, double max) implements PendingLeasePolicyRule {
    @Override
    public List<String> check(PendingLeasePolicy item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
