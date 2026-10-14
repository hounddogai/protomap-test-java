package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record StrictSubmissionExceptionLabelLengthRule(int maxLength) implements StrictSubmissionExceptionRule {
    @Override
    public List<String> check(StrictSubmissionException item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
