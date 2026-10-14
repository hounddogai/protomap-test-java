package com.acme.finance.revrec.billing.target;

import java.util.ArrayList;
import java.util.List;

public record DefaultBillingSnapshotRequiredTitleRule(String message) implements DefaultBillingSnapshotRule {
    @Override
    public List<String> check(DefaultBillingSnapshot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
