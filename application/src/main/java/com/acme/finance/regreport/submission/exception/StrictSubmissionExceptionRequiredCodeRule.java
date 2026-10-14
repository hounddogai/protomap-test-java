package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record StrictSubmissionExceptionRequiredCodeRule(String message) implements StrictSubmissionExceptionRule {
    @Override
    public List<String> check(StrictSubmissionException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
