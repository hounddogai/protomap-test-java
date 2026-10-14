package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSegmentCodeLengthRule(int maxLength) implements SubmissionSegmentRule {
    @Override
    public List<String> check(SubmissionSegment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
