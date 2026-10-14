package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationScheduleArchivedGuardRule(double limit) implements ReconciliationScheduleRule {
    @Override
    public List<String> check(ReconciliationSchedule item) {
        if (item.isArchived() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while archived", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
