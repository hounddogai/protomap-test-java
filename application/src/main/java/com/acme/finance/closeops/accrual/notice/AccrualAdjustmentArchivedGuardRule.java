package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public record AccrualAdjustmentArchivedGuardRule(double limit) implements AccrualAdjustmentRule {
    @Override
    public List<String> check(AccrualAdjustment item) {
        if (item.isArchived() && item.getMaximum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("maximum %s exceeds %s while archived", item.getMaximum(), limit)));
        }
        return new ArrayList<>();
    }
}
