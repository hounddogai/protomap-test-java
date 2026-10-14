package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSegmentChannelLengthRule(int maxLength) implements SubmissionSegmentRule {
    @Override
    public List<String> check(SubmissionSegment item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
