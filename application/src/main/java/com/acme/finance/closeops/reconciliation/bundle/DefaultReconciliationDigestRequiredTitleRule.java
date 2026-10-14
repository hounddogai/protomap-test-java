package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record DefaultReconciliationDigestRequiredTitleRule(String message) implements DefaultReconciliationDigestRule {
    @Override
    public List<String> check(DefaultReconciliationDigest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
