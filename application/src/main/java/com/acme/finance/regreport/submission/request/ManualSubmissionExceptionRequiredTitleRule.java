package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public record ManualSubmissionExceptionRequiredTitleRule(String message) implements ManualSubmissionExceptionRule {
    @Override
    public List<String> check(ManualSubmissionException item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
