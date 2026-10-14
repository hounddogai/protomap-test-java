package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record StrictSubmissionExceptionRequiredGlAccountRule(String message) implements StrictSubmissionExceptionRule {
    @Override
    public List<String> check(StrictSubmissionException item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
