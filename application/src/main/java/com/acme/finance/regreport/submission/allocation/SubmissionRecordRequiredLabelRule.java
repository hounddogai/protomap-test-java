package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionRecordRequiredLabelRule(String message) implements SubmissionRecordRule {
    @Override
    public List<String> check(SubmissionRecord item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
