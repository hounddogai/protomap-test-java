package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public record SeasonalSubmissionSnapshotRequiredCodeRule(String message) implements SeasonalSubmissionSnapshotRule {
    @Override
    public List<String> check(SeasonalSubmissionSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
