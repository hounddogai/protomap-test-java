package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultSubmissionSegmentRequiredTitleRule(String message) implements DefaultSubmissionSegmentRule {
    @Override
    public List<String> check(DefaultSubmissionSegment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
