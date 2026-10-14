package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public record SeasonalSubmissionSnapshotNameLengthRule(int maxLength) implements SeasonalSubmissionSnapshotRule {
    @Override
    public List<String> check(SeasonalSubmissionSnapshot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
