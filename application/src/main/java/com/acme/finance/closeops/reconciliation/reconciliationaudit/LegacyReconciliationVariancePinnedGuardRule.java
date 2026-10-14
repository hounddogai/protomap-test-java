package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public record LegacyReconciliationVariancePinnedGuardRule(int limit) implements LegacyReconciliationVarianceRule {
    @Override
    public List<String> check(LegacyReconciliationVariance item) {
        if (item.isPinned() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while pinned", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
