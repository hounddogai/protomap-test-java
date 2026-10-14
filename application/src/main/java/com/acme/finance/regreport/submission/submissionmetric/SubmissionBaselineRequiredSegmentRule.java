package com.acme.finance.regreport.submission.submissionmetric;

import java.util.ArrayList;
import java.util.List;

public record SubmissionBaselineRequiredSegmentRule(String message) implements SubmissionBaselineRule {
    @Override
    public List<String> check(SubmissionBaseline item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
