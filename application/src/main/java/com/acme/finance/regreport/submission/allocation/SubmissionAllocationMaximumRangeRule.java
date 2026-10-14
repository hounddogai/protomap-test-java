package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAllocationMaximumRangeRule(double min, double max) implements SubmissionAllocationRule {
    @Override
    public List<String> check(SubmissionAllocation item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
