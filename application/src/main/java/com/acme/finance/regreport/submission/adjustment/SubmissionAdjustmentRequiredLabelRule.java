package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAdjustmentRequiredLabelRule(String message) implements SubmissionAdjustmentRule {
    @Override
    public List<String> check(SubmissionAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
