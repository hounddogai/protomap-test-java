package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public record SubmissionTierTitleLengthRule(int maxLength) implements SubmissionTierRule {
    @Override
    public List<String> check(SubmissionTier item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
