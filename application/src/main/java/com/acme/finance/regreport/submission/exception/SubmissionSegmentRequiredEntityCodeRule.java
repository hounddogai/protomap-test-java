package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSegmentRequiredEntityCodeRule(String message) implements SubmissionSegmentRule {
    @Override
    public List<String> check(SubmissionSegment item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
