package com.acme.finance.revrec.billing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CappedBillingSnapshotRequiredCodeRule(String message) implements CappedBillingSnapshotRule {
    @Override
    public List<String> check(CappedBillingSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
