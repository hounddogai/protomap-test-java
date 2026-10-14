package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultSubmissionSegmentQuantityRangeRule(int min, int max) implements DefaultSubmissionSegmentRule {
    @Override
    public List<String> check(DefaultSubmissionSegment item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
