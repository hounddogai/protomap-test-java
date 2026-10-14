package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public record FallbackSubmissionOverrideRequiredDescriptionRule(
        String message) implements FallbackSubmissionOverrideRule {
    @Override
    public List<String> check(FallbackSubmissionOverride item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
