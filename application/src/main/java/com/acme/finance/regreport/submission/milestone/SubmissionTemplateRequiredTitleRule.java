package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public record SubmissionTemplateRequiredTitleRule(String message) implements SubmissionTemplateRule {
    @Override
    public List<String> check(SubmissionTemplate item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
