package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSegmentAmountRangeRule(double min, double max) implements SubmissionSegmentRule {
    @Override
    public List<String> check(SubmissionSegment item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
