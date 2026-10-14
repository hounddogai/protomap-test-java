package com.acme.finance.regreport.submission.profile;

import java.util.ArrayList;
import java.util.List;

public record SeasonalSubmissionBatchTitleLengthRule(int maxLength) implements SeasonalSubmissionBatchRule {
    @Override
    public List<String> check(SeasonalSubmissionBatch item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
