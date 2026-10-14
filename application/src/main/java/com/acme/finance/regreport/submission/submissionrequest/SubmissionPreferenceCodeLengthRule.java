package com.acme.finance.regreport.submission.submissionrequest;

import java.util.ArrayList;
import java.util.List;

public record SubmissionPreferenceCodeLengthRule(int maxLength) implements SubmissionPreferenceRule {
    @Override
    public List<String> check(SubmissionPreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
