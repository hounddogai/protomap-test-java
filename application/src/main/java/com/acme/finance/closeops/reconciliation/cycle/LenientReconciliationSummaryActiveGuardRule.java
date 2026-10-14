package com.acme.finance.closeops.reconciliation.cycle;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationSummaryActiveGuardRule(double limit) implements LenientReconciliationSummaryRule {
    @Override
    public List<String> check(LenientReconciliationSummary item) {
        if (item.isActive() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while active", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
