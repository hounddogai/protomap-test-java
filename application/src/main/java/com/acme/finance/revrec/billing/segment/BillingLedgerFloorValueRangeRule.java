package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.List;

public record BillingLedgerFloorValueRangeRule(double min, double max) implements BillingLedgerRule {
    @Override
    public List<String> check(BillingLedger item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
