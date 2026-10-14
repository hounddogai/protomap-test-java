package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAccrualAssignmentVisibleGuardRule(int limit) implements PrimaryAccrualAssignmentRule {
    @Override
    public List<String> check(PrimaryAccrualAssignment item) {
        if (item.isVisible() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while visible", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
