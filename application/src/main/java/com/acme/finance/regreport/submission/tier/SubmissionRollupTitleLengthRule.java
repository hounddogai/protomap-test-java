package com.acme.finance.regreport.submission.tier;

import java.util.ArrayList;
import java.util.List;

public record SubmissionRollupTitleLengthRule(int maxLength) implements SubmissionRollupRule {
    @Override
    public List<String> check(SubmissionRollup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
