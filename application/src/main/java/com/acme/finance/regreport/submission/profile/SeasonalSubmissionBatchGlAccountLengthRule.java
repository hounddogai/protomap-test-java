package com.acme.finance.regreport.submission.profile;

import java.util.ArrayList;
import java.util.List;

public record SeasonalSubmissionBatchGlAccountLengthRule(int maxLength) implements SeasonalSubmissionBatchRule {
    @Override
    public List<String> check(SeasonalSubmissionBatch item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
