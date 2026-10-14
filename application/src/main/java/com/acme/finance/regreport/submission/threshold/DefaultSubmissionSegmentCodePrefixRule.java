package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultSubmissionSegmentCodePrefixRule(String prefix) implements DefaultSubmissionSegmentRule {
    @Override
    public List<String> check(DefaultSubmissionSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
