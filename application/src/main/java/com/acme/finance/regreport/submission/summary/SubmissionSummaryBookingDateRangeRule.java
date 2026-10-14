package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSummaryBookingDateRangeRule(int min, int max) implements SubmissionSummaryRule {
    @Override
    public List<String> check(SubmissionSummary item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
