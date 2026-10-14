package com.acme.finance.regreport.submission.profile;

import java.util.ArrayList;
import java.util.List;

public record SeasonalSubmissionBatchRequiredTitleRule(String message) implements SeasonalSubmissionBatchRule {
    @Override
    public List<String> check(SeasonalSubmissionBatch item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
