package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record WeightedSubmissionCycleTitleLengthRule(int maxLength) implements WeightedSubmissionCycleRule {
    @Override
    public List<String> check(WeightedSubmissionCycle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
