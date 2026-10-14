package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record DefaultReconciliationDigestVisibleGuardRule(int limit) implements DefaultReconciliationDigestRule {
    @Override
    public List<String> check(DefaultReconciliationDigest item) {
        if (item.isVisible() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while visible", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
