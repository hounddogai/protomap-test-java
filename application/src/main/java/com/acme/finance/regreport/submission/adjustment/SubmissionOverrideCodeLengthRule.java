package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.List;

public record SubmissionOverrideCodeLengthRule(int maxLength) implements SubmissionOverrideRule {
    @Override
    public List<String> check(SubmissionOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
