package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSegmentEntityCodeLengthRule(int maxLength) implements SubmissionSegmentRule {
    @Override
    public List<String> check(SubmissionSegment item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
