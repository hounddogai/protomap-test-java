package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.List;

public record SubmissionOverrideLabelLengthRule(int maxLength) implements SubmissionOverrideRule {
    @Override
    public List<String> check(SubmissionOverride item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
