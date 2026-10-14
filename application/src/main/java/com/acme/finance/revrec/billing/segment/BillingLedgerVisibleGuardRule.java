package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.List;

public record BillingLedgerVisibleGuardRule(double limit) implements BillingLedgerRule {
    @Override
    public List<String> check(BillingLedger item) {
        if (item.isVisible() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while visible", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
