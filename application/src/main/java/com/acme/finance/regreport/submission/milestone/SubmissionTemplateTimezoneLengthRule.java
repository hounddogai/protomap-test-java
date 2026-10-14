package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public record SubmissionTemplateTimezoneLengthRule(int maxLength) implements SubmissionTemplateRule {
    @Override
    public List<String> check(SubmissionTemplate item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
