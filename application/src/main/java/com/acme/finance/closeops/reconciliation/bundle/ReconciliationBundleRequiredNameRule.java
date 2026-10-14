package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationBundleRequiredNameRule(String message) implements ReconciliationBundleRule {
    @Override
    public List<String> check(ReconciliationBundle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
