package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;

public record StrictSubmissionAdjustmentRequiredChannelRule(String message) implements StrictSubmissionAdjustmentRule {
    @Override
    public List<String> check(StrictSubmissionAdjustment item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
