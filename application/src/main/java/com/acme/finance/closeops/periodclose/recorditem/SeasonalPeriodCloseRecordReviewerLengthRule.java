package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseRecordReviewerLengthRule(int maxLength) implements SeasonalPeriodCloseRecordRule {
    @Override
    public List<String> check(SeasonalPeriodCloseRecord item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
