package com.acme.finance.regreport.submission.target;

import java.util.ArrayList;
import java.util.List;

public record SubmissionTargetLabelLengthRule(int maxLength) implements SubmissionTargetRule {
    @Override
    public List<String> check(SubmissionTarget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
