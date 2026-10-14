package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionOverrideRequiredCodeRule(String message) implements PendingSubmissionOverrideRule {
    @Override
    public List<String> check(PendingSubmissionOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
