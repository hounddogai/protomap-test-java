package com.acme.finance.regreport.submission.window;

import java.util.ArrayList;
import java.util.List;

public record SubmissionExceptionRequiredTitleRule(String message) implements SubmissionExceptionRule {
    @Override
    public List<String> check(SubmissionException item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
