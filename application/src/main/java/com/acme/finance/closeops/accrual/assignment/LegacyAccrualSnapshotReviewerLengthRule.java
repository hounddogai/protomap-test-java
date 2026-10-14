package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualSnapshotReviewerLengthRule(int maxLength) implements LegacyAccrualSnapshotRule {
    @Override
    public List<String> check(LegacyAccrualSnapshot item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
