package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record ManualSubmissionRecordRequiredSummaryRule(String message) implements ManualSubmissionRecordRule {
    @Override
    public List<String> check(ManualSubmissionRecord item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
