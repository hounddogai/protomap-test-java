package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;

public record SubmissionDraftRequiredTitleRule(String message) implements SubmissionDraftRule {
    @Override
    public List<String> check(SubmissionDraft item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
