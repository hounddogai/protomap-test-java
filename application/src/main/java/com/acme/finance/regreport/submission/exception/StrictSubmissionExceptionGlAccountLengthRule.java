package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record StrictSubmissionExceptionGlAccountLengthRule(int maxLength) implements StrictSubmissionExceptionRule {
    @Override
    public List<String> check(StrictSubmissionException item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
