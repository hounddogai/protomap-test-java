package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSummaryTitleLengthRule(int maxLength) implements SubmissionSummaryRule {
    @Override
    public List<String> check(SubmissionSummary item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
