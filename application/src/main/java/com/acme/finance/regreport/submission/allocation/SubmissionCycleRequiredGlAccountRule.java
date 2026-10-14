package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionCycleRequiredGlAccountRule(String message) implements SubmissionCycleRule {
    @Override
    public List<String> check(SubmissionCycle item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
