package com.acme.finance.regreport.submission.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalSubmissionBatchCodePrefixRule(String prefix) implements SeasonalSubmissionBatchRule {
    @Override
    public List<String> check(SeasonalSubmissionBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
