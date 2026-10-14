package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public record SubmissionRequestRequiredTitleRule(String message) implements SubmissionRequestRule {
    @Override
    public List<String> check(SubmissionRequest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
