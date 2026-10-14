package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseManifestReviewerLengthRule(int maxLength) implements PeriodCloseManifestRule {
    @Override
    public List<String> check(PeriodCloseManifest item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
